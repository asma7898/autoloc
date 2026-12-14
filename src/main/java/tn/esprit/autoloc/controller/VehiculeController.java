package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifier")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @GetMapping("/all")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicule();
    }

    @DeleteMapping("/supprimer/{id}")
    public void supprimerVehiculeById(@PathVariable Long id) {
        vehiculeService.supprimerVehiculeById(id);
    }

    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===================== Partie 1 : Keywords (requêtes dérivées) =====================

    @GetMapping("/statut/{statut}")
    public List<Vehicule> getVehiculesParStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.getVehiculesParStatut(statut);
    }

    @GetMapping("/categorie/{categorie}/tarif-max/{tarifMax}")
    public List<Vehicule> getVehiculesParCategorieEtTarifMax(@PathVariable CategorieVehicule categorie,
                                                             @PathVariable BigDecimal tarifMax) {
        return vehiculeService.getVehiculesParCategorieEtTarifMax(categorie, tarifMax);
    }

    @GetMapping("/ville/{ville}")
    public List<Vehicule> getVehiculesParVille(@PathVariable String ville) {
        return vehiculeService.getVehiculesParVille(ville);
    }

    // ===================== Partie 2 : JPQL (@Query) =====================

    @GetMapping("/disponibles")
    public List<Vehicule> rechercherVehiculesDisponibles(@RequestParam String ville,
                                                         @RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherVehiculesDisponibles(ville, categorie);
    }

    @GetMapping("/count/agence/{idAgence}/statut/{statut}")
    public Long compterVehiculesAgenceParStatut(@PathVariable Long idAgence,
                                                @PathVariable StatutVehicule statut) {
        return vehiculeService.compterVehiculesAgenceParStatut(idAgence, statut);
    }

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    @GetMapping("/recherche-marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // ===================== Atelier JPQL =====================

    @GetMapping("/libres-periode")
    public List<Vehicule> getVehiculesLibresSurPeriode(@RequestParam String ville,
                                                       @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
                                                       @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return vehiculeService.getVehiculesLibresSurPeriode(ville, debut, fin);
    }

    @GetMapping("/equipement")
    public List<Vehicule> getVehiculesParEquipement(@RequestParam String libelle) {
        return vehiculeService.getVehiculesParEquipement(libelle);
    }

    // ===================== Scénario 1 : DTO =====================

    @Operation(summary = "Scénario 1 - Ajouter un véhicule via VehiculeDTO")
    @PostMapping("/dto/ajouter")
    public ResponseEntity<VehiculeDTO> ajouterVehiculeDto(@Valid @RequestBody VehiculeDTO vehiculeDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.ajouterVehiculeDto(vehiculeDTO));
    }

    @Operation(summary = "Scénario 1 - Lister les véhicules (VehiculeDTO)")
    @GetMapping("/dto/all")
    public List<VehiculeDTO> getAllVehiculesDto() {
        return vehiculeService.getAllVehiculesDto();
    }
}
