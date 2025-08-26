package com.estm.repository;


import com.estm.Entites.Batiment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BatimentRepository extends JpaRepository<Batiment, Long> {

    // Trouver un bâtiment par code
    Optional<Batiment> findByCode(String code);

    // Trouver un bâtiment par nom
    Optional<Batiment> findByNom(String nom);

    // Trouver les bâtiments actifs
    List<Batiment> findByActifTrue();

    // Trouver les bâtiments inactifs
    List<Batiment> findByActifFalse();

    // Trouver les bâtiments par adresse contenant une chaîne
    List<Batiment> findByAdresseContainingIgnoreCase(String adresse);

    // Compter les bâtiments actifs
    long countByActifTrue();

    // Vérifier si un code existe déjà
    boolean existsByCode(String code);

    // Vérifier si un nom existe déjà
    boolean existsByNom(String nom);

    // Requête personnalisée : bâtiments avec nombre de salles
    @Query("SELECT b, COUNT(s) as nbSalles FROM Batiment b " +
            "LEFT JOIN b.salles s WHERE b.actif = true AND s.active = true " +
            "GROUP BY b ORDER BY nbSalles DESC")
    List<Object[]> findBatimentsAvecNombreSallesActives();

    // Requête personnalisée : bâtiments avec capacité totale
    @Query("SELECT b, SUM(s.capacite) as capaciteTotale FROM Batiment b " +
            "LEFT JOIN b.salles s WHERE b.actif = true AND s.active = true " +
            "GROUP BY b ORDER BY capaciteTotale DESC")
    List<Object[]> findBatimentsAvecCapaciteTotale();

    // Trouver les bâtiments avec des salles disponibles pour une période
    @Query("SELECT DISTINCT b FROM Batiment b JOIN b.salles s WHERE s.active = true AND s.id NOT IN " +
            "(SELECT r.salle.id FROM Reservation r WHERE r.statut = 'CONFIRME' AND " +
            "((r.dateDebut < :fin AND r.dateFin > :debut)))")
    List<Batiment> findBatimentsAvecSallesDisponibles(@Param("debut") LocalDateTime debut,
                                                      @Param("fin") LocalDateTime fin);

    // Trouver les bâtiments par nombre d'étages
    List<Batiment> findByNombreEtages(Integer nombreEtages);

    // Trouver les bâtiments avec plus d'un certain nombre d'étages
    List<Batiment> findByNombreEtagesGreaterThanEqual(Integer nombreEtagesMin);
}