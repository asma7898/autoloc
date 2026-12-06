package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    // ===================== Atelier JPQL =====================

    // JPQL 5. Total encaissé par mode de paiement (agrégation SUM + GROUP BY)
    @Query("SELECT p.modePaiement, SUM(p.montant) FROM Paiement p GROUP BY p.modePaiement ORDER BY SUM(p.montant) DESC")
    List<Object[]> totalParModePaiement();
}
