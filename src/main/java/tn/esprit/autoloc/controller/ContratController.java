package tn.esprit.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrats")
public class ContratController {

    private final IContratService contratService;

    @PostMapping("/ajouter")
    public Contrat ajouterContrat(@RequestBody Contrat contrat) {
        return contratService.ajouterContrat(contrat);
    }

    @PutMapping("/modifier")
    public Contrat modifierContrat(@RequestBody Contrat contrat) {
        return contratService.modifierContrat(contrat);
    }

    @GetMapping("/{id}")
    public Contrat getContratById(@PathVariable Long id) {
        return contratService.getContratById(id);
    }

    @GetMapping("/all")
    public List<Contrat> getAllContrats() {
        return contratService.getAllContrat();
    }

    @DeleteMapping("/supprimer/{id}")
    public Contrat supprimerContratById(@PathVariable Long id) {
        return contratService.supprimerContratById(id);
    }

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    @GetMapping("/{idContrat}/total-paiements")
    public BigDecimal getTotalPaiementsContrat(@PathVariable Long idContrat) {
        return contratService.getTotalPaiementsContrat(idContrat);
    }

    // ===================== Atelier JPQL =====================

    @GetMapping("/client/{idClient}")
    public List<Contrat> getContratsParClient(@PathVariable Long idClient) {
        return contratService.getContratsParClient(idClient);
    }
}
