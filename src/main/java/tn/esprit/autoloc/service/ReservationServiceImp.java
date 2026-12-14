package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImp implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ReservationMapper reservationMapper;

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

    // ===================== Scénario 2 : DTO =====================

    @Override
    @Transactional
    public ReservationResponseDTO ajouterReservationDto(ReservationRequestDTO requestDTO) {
        // 1. Règle métier : la date de fin doit suivre la date de début
        if (requestDTO.getDateFin().isBefore(requestDTO.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit être postérieure à la date de début");
        }
        // 2. Résolution du client et du véhicule à partir de leurs identifiants
        Client client = clientRepository.findById(requestDTO.getIdClient())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable : " + requestDTO.getIdClient()));
        Vehicule vehicule = vehiculeRepository.findById(requestDTO.getIdVehicule())
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable : " + requestDTO.getIdVehicule()));
        if (vehicule.getStatut() == StatutVehicule.MAINTENANCE) {
            throw new IllegalStateException("Le véhicule " + vehicule.getImmatriculation() + " est en maintenance");
        }
        // 3. DTO -> Entité, puis affectation des relations et du statut initial
        Reservation reservation = reservationMapper.toEntity(requestDTO);
        reservation.setClient(client);
        reservation.setVehicule(vehicule);
        reservation.setStatut(StatutReservation.EN_ATTENTE);
        // 4. Sauvegarde puis Entité -> DTO de réponse
        return reservationMapper.toResponseDto(reservationRepository.save(reservation));
    }
}
