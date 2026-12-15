package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Slf4j
@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {
    //@Autowired
    //private VehiculeRepository vehiculeRepository;
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    private final AgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }
    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getAllVehicule() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void supprimerVehiculeById(Long id) {
        vehiculeRepository.deleteById(id);

    }

    // Vehicule est le propriétaire de la relation @ManyToMany
    // (Equipement est le côté inverse : mappedBy = "equipements")
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule != null && equipement != null && !vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
            vehiculeRepository.save(vehicule);
        }
        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule != null && equipement != null) {
            vehicule.getEquipements().remove(equipement);
            vehiculeRepository.save(vehicule);
        }
        return vehicule;
    }

    // ===================== Partie 1 : Keywords (requêtes dérivées) =====================

    @Override
    public List<Vehicule> getVehiculesParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    public List<Vehicule> getVehiculesParCategorieEtTarifMax(CategorieVehicule categorie, BigDecimal tarifMax) {
        return vehiculeRepository.findByCategorieAndTarifJournalierLessThanEqual(categorie, tarifMax);
    }

    @Override
    public List<Vehicule> getVehiculesParVille(String ville) {
        return vehiculeRepository.findByAgenceVilleOrderByTarifJournalierAsc(ville);
    }

    // ===================== Partie 2 : JPQL (@Query) =====================

    @Override
    public List<Vehicule> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie) {
        return vehiculeRepository.rechercherVehiculesDisponibles(ville, categorie);
    }

    @Override
    public Long compterVehiculesAgenceParStatut(Long idAgence, StatutVehicule statut) {
        return vehiculeRepository.compterVehiculesAgenceParStatut(idAgence, statut);
    }

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.rechercherParMarqueNative(marque);
    }

    // ===================== Atelier JPQL =====================

    @Override
    public List<Vehicule> getVehiculesLibresSurPeriode(String ville, LocalDate debut, LocalDate fin) {
        return vehiculeRepository.findVehiculesLibresSurPeriode(ville, debut, fin);
    }

    @Override
    public List<Vehicule> getVehiculesParEquipement(String libelle) {
        return vehiculeRepository.findVehiculesParEquipement(libelle);
    }

    // ===================== Scénario 1 : DTO =====================

    @Override
    @Transactional
    public VehiculeDTO ajouterVehiculeDto(VehiculeDTO vehiculeDTO) {
        // 1. DTO -> Entité
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);
        vehicule.setId(null);
        // 2. Statut par défaut : un nouveau véhicule est disponible
        if (vehicule.getStatut() == null) {
            vehicule.setStatut(StatutVehicule.DISPONIBLE);
        }
        // 3. Rattachement à l'agence à partir de son identifiant
        if (vehiculeDTO.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(vehiculeDTO.getIdAgence())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Agence introuvable : " + vehiculeDTO.getIdAgence()));
            vehicule.setAgence(agence);
        }
        // 4. Sauvegarde puis Entité -> DTO
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public List<VehiculeDTO> getAllVehiculesDto() {
        return vehiculeMapper.toDtoList(vehiculeRepository.findAll());
    }

    // ===================== Spring Scheduling =====================

    private static final DateTimeFormatter FORMAT_DATE =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Question 1 : démarre 5 s après le lancement, puis toutes les 60 s
    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        log.info("[Actualisation véhicules] Date/heure : {} | Nombre total de véhicules : {}",
                LocalDateTime.now().format(FORMAT_DATE), vehicules.size());
    }

    // Question 3 : tous les lundis à 09h00 (sec min heure jour mois jourSemaine)
    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int total = vehicules.size();
        log.info("========== RAPPORT HEBDOMADAIRE DES VÉHICULES ==========");
        log.info("Nombre total de véhicules : {}", total);
        log.info("Date de génération        : {}", LocalDateTime.now().format(FORMAT_DATE));
        log.info("========================================================");
    }
}
