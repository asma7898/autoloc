package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // ===================== Partie 2 : JPQL (@Query) =====================

    // 6. Réservations d'un client ayant un statut donné
    @Query("SELECT r FROM Reservation r WHERE r.client.id = :idClient AND r.statut = :statut")
    List<Reservation> findReservationsClientParStatut(@Param("idClient") Long idClient,
                                                      @Param("statut") StatutReservation statut);

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    // 9. Clôture des réservations confirmées dont la date de fin est dépassée
    @Modifying
    @Query(value = "UPDATE reservation SET statut = 'TERMINEE' " +
            "WHERE statut = 'CONFIRMEE' AND date_fin < CURRENT_DATE", nativeQuery = true)
    int cloturerReservationsExpirees();

    // ===================== Atelier JPQL =====================

    // JPQL 3. Réservations qui commencent entre deux dates, triées par date de début
    @Query("SELECT r FROM Reservation r WHERE r.dateDebut BETWEEN :debut AND :fin ORDER BY r.dateDebut ASC")
    List<Reservation> findReservationsEntreDates(@Param("debut") LocalDate debut,
                                                 @Param("fin") LocalDate fin);
}
