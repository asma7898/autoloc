package tn.esprit.autoloc.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.StatutReservation;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Scénario 2 : DTO renvoyé par l'API après la création d'une réservation.
 * Vue "à plat" : informations du client et du véhicule sans exposer les entités.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDTO {

    private Long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Client
    private Long idClient;
    private String nomCompletClient;

    // Véhicule
    private Long idVehicule;
    private String immatriculation;
    private String marqueModele;

    // Calculs
    private long nombreJours;
    private BigDecimal montantEstime;
}
