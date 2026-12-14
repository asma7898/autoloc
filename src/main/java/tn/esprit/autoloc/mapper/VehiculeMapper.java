package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;

import java.util.List;

/**
 * Scénario 1 : mapper MapStruct Vehicule <-> VehiculeDTO.
 * L'implémentation est générée à la compilation (componentModel = "spring" => bean injectable).
 */
@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "agence.id", target = "idAgence")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDto(Vehicule vehicule);

    // L'agence est résolue dans le service à partir de idAgence
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeDTO vehiculeDTO);

    List<VehiculeDTO> toDtoList(List<Vehicule> vehicules);
}
