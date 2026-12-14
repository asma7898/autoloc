package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping("/ajouter")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/all")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservation();
    }

    // ===================== Partie 2 : JPQL (@Query) =====================

    @GetMapping("/client/{idClient}/statut/{statut}")
    public List<Reservation> getReservationsClientParStatut(@PathVariable Long idClient,
                                                            @PathVariable StatutReservation statut) {
        return reservationService.getReservationsClientParStatut(idClient, statut);
    }

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    @PutMapping("/cloturer-expirees")
    public int cloturerReservationsExpirees() {
        return reservationService.cloturerReservationsExpirees();
    }

    // ===================== Atelier JPQL =====================

    @GetMapping("/entre-dates")
    public List<Reservation> getReservationsEntreDates(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
                                                       @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return reservationService.getReservationsEntreDates(debut, fin);
    }

    // ===================== Scénario 2 : DTO =====================

    @Operation(summary = "Scénario 2 - Créer une réservation via ReservationRequestDTO")
    @PostMapping("/dto/ajouter")
    public ResponseEntity<ReservationResponseDTO> ajouterReservationDto(@Valid @RequestBody ReservationRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.ajouterReservationDto(requestDTO));
    }
}
