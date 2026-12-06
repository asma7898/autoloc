package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Contrat;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    // 8. Montant total déjà payé pour un contrat (somme des paiements)
    @Query(value = "SELECT COALESCE(SUM(p.montant), 0) FROM paiement p WHERE p.c_id = :idContrat", nativeQuery = true)
    BigDecimal calculerTotalPaiementsContrat(@Param("idContrat") Long idContrat);

    // ===================== Atelier JPQL =====================

    // JPQL 6. Contrats d'un client (navigation Contrat -> Reservation -> Client)
    @Query("SELECT c FROM Contrat c WHERE c.reservation.client.id = :idClient ORDER BY c.dateSignature DESC")
    List<Contrat> findContratsParClient(@Param("idClient") Long idClient);
}
