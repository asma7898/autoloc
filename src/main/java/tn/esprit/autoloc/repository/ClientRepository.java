package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Client;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // ===================== Atelier JPQL =====================

    // JPQL 4. Clients ayant réservé un véhicule d'une agence située dans une ville donnée
    @Query("SELECT DISTINCT r.client FROM Reservation r WHERE r.vehicule.agence.ville = :ville")
    List<Client> findClientsParVilleAgence(@Param("ville") String ville);
}
