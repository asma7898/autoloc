package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {
    public  Vehicule ajouterVehicule(Vehicule vehicule);
    public Vehicule modifierVehicule(Vehicule vehicule);
    public Vehicule getVehiculeById(Long id);
    public List<Vehicule> getAllVehicule();
    public void supprimerVehiculeById(Long id);
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Partie 1 : Keywords (requêtes dérivées)
    public List<Vehicule> getVehiculesParStatut(StatutVehicule statut);
    public List<Vehicule> getVehiculesParCategorieEtTarifMax(CategorieVehicule categorie, BigDecimal tarifMax);
    public List<Vehicule> getVehiculesParVille(String ville);

    // Partie 2 : JPQL
    public List<Vehicule> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie);
    public Long compterVehiculesAgenceParStatut(Long idAgence, StatutVehicule statut);

    // Partie 3 : SQL natif
    public List<Vehicule> rechercherParMarque(String marque);

    // Atelier JPQL
    public List<Vehicule> getVehiculesLibresSurPeriode(String ville, LocalDate debut, LocalDate fin);
    public List<Vehicule> getVehiculesParEquipement(String libelle);

    // Scénario 1 : DTO
    public VehiculeDTO ajouterVehiculeDto(VehiculeDTO vehiculeDTO);
    public List<VehiculeDTO> getAllVehiculesDto();

}
