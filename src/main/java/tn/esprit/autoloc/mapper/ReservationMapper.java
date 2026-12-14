package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

/**
 * Scénario 2 : mapper MapStruct Reservation <-> ReservationRequestDTO / ReservationResponseDTO.
 */
@Mapper(componentModel = "spring")
public interface ReservationMapper {

    // Le client, le véhicule et le statut sont fixés dans le service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    Reservation toEntity(ReservationRequestDTO requestDTO);

    @Mapping(source = "client.id", target = "idClient")
    @Mapping(target = "nomCompletClient",
            expression = "java(reservation.getClient().getPrenom() + \" \" + reservation.getClient().getNom())")
    @Mapping(source = "vehicule.id", target = "idVehicule")
    @Mapping(source = "vehicule.immatriculation", target = "immatriculation")
    @Mapping(target = "marqueModele",
            expression = "java(reservation.getVehicule().getMarque() + \" \" + reservation.getVehicule().getModele())")
    @Mapping(target = "nombreJours", expression = "java(nombreJours(reservation))")
    @Mapping(target = "montantEstime", expression = "java(montantEstime(reservation))")
    ReservationResponseDTO toResponseDto(Reservation reservation);

    // Durée de location (jour de début et jour de fin inclus)
    default long nombreJours(Reservation reservation) {
        return ChronoUnit.DAYS.between(reservation.getDateDebut(), reservation.getDateFin()) + 1;
    }

    // Montant estimé = tarif journalier x nombre de jours
    default BigDecimal montantEstime(Reservation reservation) {
        BigDecimal tarif = reservation.getVehicule().getTarifJournalier();
        return tarif == null ? BigDecimal.ZERO : tarif.multiply(BigDecimal.valueOf(nombreJours(reservation)));
    }
}
