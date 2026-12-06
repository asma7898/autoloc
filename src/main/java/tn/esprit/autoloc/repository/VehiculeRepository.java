package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    // ===================== Partie 1 : Keywords (requêtes dérivées) =====================

    // 1. Véhicules ayant un statut donné (DISPONIBLE, LOUE, MAINTENANCE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 2. Véhicules d'une catégorie dont le tarif journalier est <= tarifMax
    List<Vehicule> findByCategorieAndTarifJournalierLessThanEqual(CategorieVehicule categorie, BigDecimal tarifMax);

    // 3. Véhicules d'une ville (via l'agence), triés par tarif croissant
    List<Vehicule> findByAgenceVilleOrderByTarifJournalierAsc(String ville);

    // ===================== Partie 2 : JPQL (@Query) =====================

    // 4. Véhicules disponibles d'une catégorie dans une ville donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.ville = :ville " +
            "AND v.categorie = :categorie AND v.statut = tn.esprit.autoloc.domain.StatutVehicule.DISPONIBLE")
    List<Vehicule> rechercherVehiculesDisponibles(@Param("ville") String ville,
                                                  @Param("categorie") CategorieVehicule categorie);

    // 5. Nombre de véhicules d'une agence ayant un statut donné
    @Query("SELECT COUNT(v) FROM Vehicule v WHERE v.agence.id = :idAgence AND v.statut = :statut")
    Long compterVehiculesAgenceParStatut(@Param("idAgence") Long idAgence,
                                         @Param("statut") StatutVehicule statut);

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    // 7. Recherche des véhicules dont la marque contient un mot-clé
    @Query(value = "SELECT * FROM vehicule WHERE marque LIKE CONCAT('%', :marque, '%')", nativeQuery = true)
    List<Vehicule> rechercherParMarqueNative(@Param("marque") String marque);

    // ===================== Atelier JPQL =====================

    // JPQL 1. Véhicules d'une ville libres sur une période (aucune réservation non annulée qui chevauche)
    @Query("SELECT v FROM Vehicule v WHERE v.agence.ville = :ville " +
            "AND v.statut <> tn.esprit.autoloc.domain.StatutVehicule.MAINTENANCE " +
            "AND NOT EXISTS (SELECT r FROM Reservation r WHERE r.vehicule = v " +
            "AND r.statut <> tn.esprit.autoloc.domain.StatutReservation.ANNULEE " +
            "AND r.dateDebut <= :fin AND r.dateFin >= :debut)")
    List<Vehicule> findVehiculesLibresSurPeriode(@Param("ville") String ville,
                                                 @Param("debut") LocalDate debut,
                                                 @Param("fin") LocalDate fin);

    // JPQL 2. Véhicules équipés d'un équipement donné (jointure sur la relation ManyToMany)
    @Query("SELECT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findVehiculesParEquipement(@Param("libelle") String libelle);
}
