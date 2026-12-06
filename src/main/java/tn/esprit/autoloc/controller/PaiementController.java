package tn.esprit.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/paiements")
public class PaiementController {

    private final IPaiementService paiementService;

    @PostMapping("/ajouter")
    public Paiement ajouterPaiement(@RequestBody Paiement paiement) {
        return paiementService.ajouterPaiement(paiement);
    }

    @GetMapping("/all")
    public List<Paiement> getAllPaiements() {
        return paiementService.getAllPaiement();
    }

    // ===================== Atelier JPQL =====================

    @GetMapping("/total-par-mode")
    public List<Object[]> getTotalParModePaiement() {
        return paiementService.getTotalParModePaiement();
    }
}
