package com.estm.repository;


import com.estm.Entites.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Long> {

    // Trouver une salle par son nom
    Optional<Salle> findByNom(String nom);

    // Trouver les salles par capacité minimale
    List<Salle> findByCapaciteGreaterThanEqual(Integer capaciteMin);

    // Trouver les salles avec projecteur
    List<Salle> findByProjecteurTrue();

    // Trouver les salles avec ordinateurs
    List<Salle> findByOrdinateursTrue();

    // Trouver les salles par bâtiment
    List<Salle> findByBatiment(String batiment);

    // Trouver les salles par étage
    List<Salle> findByEtage(Integer etage);

    // Trouver les salles actives
    List<Salle> findByActiveTrue();

    // Trouver les salles inactives
    List<Salle> findByActiveFalse();

    // Compter le nombre de salles actives
    long countByActiveTrue();

    // Compter le nombre de salles par capacité
    long countByCapaciteGreaterThanEqual(Integer capaciteMin);

    // Trouver les salles par nom contenant une chaîne (recherche)
    List<Salle> findByNomContainingIgnoreCase(String nom);

    // Requête personnalisée : salles disponibles pour une période
    @Query("SELECT s FROM Salle s WHERE s.active = true AND s.id NOT IN " +
            "(SELECT r.salle.id FROM Reservation r WHERE " +
            "r.statut = 'CONFIRME' AND " +
            "((r.dateDebut < :fin AND r.dateFin > :debut)))")
    List<Salle> findSallesDisponiblesPourPeriode(@Param("debut") LocalDateTime debut,
                                                 @Param("fin") LocalDateTime fin);

    // Requête personnalisée : salles par capacité et équipement
    @Query("SELECT s FROM Salle s WHERE s.active = true AND s.capacite >= :capaciteMin " +
            "AND (:avecProjecteur IS NULL OR s.projecteur = :avecProjecteur) " +
            "AND (:avecOrdinateurs IS NULL OR s.ordinateurs = :avecOrdinateurs)")
    List<Salle> findSallesAvecCritères(@Param("capaciteMin") Integer capaciteMin,
                                       @Param("avecProjecteur") Boolean avecProjecteur,
                                       @Param("avecOrdinateurs") Boolean avecOrdinateurs);
}