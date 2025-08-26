package com.estm.repository;



import com.estm.Entites.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DepartementRepository extends JpaRepository<Departement, Long> {

    // Trouver un département par code
    Optional<Departement> findByCode(String code);

    // Trouver un département par nom
    Optional<Departement> findByNom(String nom);

    // Trouver les départements actifs
    List<Departement> findByActifTrue();

    // Trouver les départements inactifs
    List<Departement> findByActifFalse();

    // Trouver les départements par bâtiment
    List<Departement> findByBatiment(String batiment);

    // Trouver les départements par nom contenant une chaîne (recherche)
    List<Departement> findByNomContainingIgnoreCase(String nom);

    // Compter les départements actifs
    long countByActifTrue();

    // Vérifier si un code existe déjà
    boolean existsByCode(String code);

    // Vérifier si un nom existe déjà
    boolean existsByNom(String nom);

    // Requête personnalisée : départements avec nombre de professeurs
    @Query("SELECT d, COUNT(p) as nbProfesseurs FROM Departement d " +
            "LEFT JOIN d.professeurs p WHERE d.actif = true " +
            "GROUP BY d ORDER BY nbProfesseurs DESC")
    List<Object[]> findDepartementsAvecNombreProfesseurs();

    // Requête personnalisée : bâtiments avec départements
    @Query("SELECT DISTINCT d.batiment FROM Departement d WHERE d.batiment IS NOT NULL")
    List<String> findBatimentsAvecDepartements();

    // Trouver les départements sans professeurs
    @Query("SELECT d FROM Departement d WHERE d.actif = true AND " +
            "NOT EXISTS (SELECT p FROM Professeur p WHERE p.departement = d.nom)")
    List<Departement> findDepartementsSansProfesseurs();
}
