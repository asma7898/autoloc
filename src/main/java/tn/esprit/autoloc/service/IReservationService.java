package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    public Reservation ajouterReservation(Reservation reservation);
    public Reservation modifierReservation(Reservation reservation);
    public Reservation getReservationById(Long id);
    public List<Reservation> getAllReservation();
    public Reservation supprimerReservationById(Long id);

    // Partie 2 : JPQL
    public List<Reservation> getReservationsClientParStatut(Long idClient, StatutReservation statut);

    // Partie 3 : SQL natif
    public int cloturerReservationsExpirees();

    // Atelier JPQL
    public List<Reservation> getReservationsEntreDates(LocalDate debut, LocalDate fin);

    // Scénario 2 : DTO
    public ReservationResponseDTO ajouterReservationDto(ReservationRequestDTO requestDTO);
}
