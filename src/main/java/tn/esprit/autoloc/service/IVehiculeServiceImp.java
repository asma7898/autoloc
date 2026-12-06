package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {
    //@Autowired
    //private VehiculeRepository vehiculeRepository;
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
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
}
