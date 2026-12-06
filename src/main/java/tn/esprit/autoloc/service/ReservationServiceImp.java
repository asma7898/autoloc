package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImp implements IReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> getAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation supprimerReservationById(Long id) {
        Reservation reservation = getReservationById(id);
        if (reservation != null) {
            reservationRepository.deleteById(id);
        }
        return reservation;
    }

    // ===================== Partie 2 : JPQL (@Query) =====================

    @Override
    public List<Reservation> getReservationsClientParStatut(Long idClient, StatutReservation statut) {
        return reservationRepository.findReservationsClientParStatut(idClient, statut);
    }

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    // @Transactional obligatoire : la requête native @Modifying modifie la base
    @Override
    @Transactional
    public int cloturerReservationsExpirees() {
        return reservationRepository.cloturerReservationsExpirees();
    }

    // ===================== Atelier JPQL =====================

    @Override
    public List<Reservation> getReservationsEntreDates(LocalDate debut, LocalDate fin) {
        return reservationRepository.findReservationsEntreDates(debut, fin);
    }
}
