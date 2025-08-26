package com.estm.repository;

import com.estm.Entites.Professeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {

    // Trouver un professeur par email
    Optional<Professeur> findByEmail(String email);

    // Trouver les professeurs par département
    List<Professeur> findByDepartement(String departement);

    // Trouver les professeurs actifs
    List<Professeur> findByActifTrue();

    // Trouver les professeurs inactifs
    List<Professeur> findByActifFalse();

    // Trouver les professeurs par nom (recherche insensible à la casse)
    List<Professeur> findByNomContainingIgnoreCase(String nom);

    // Trouver les professeurs par prénom (recherche insensible à la casse)
    List<Professeur> findByPrenomContainingIgnoreCase(String prenom);

    // Trouver les professeurs par nom et prénom
    List<Professeur> findByNomAndPrenom(String nom, String prenom);

    // Compter les professeurs actifs
    long countByActifTrue();

    // Compter les professeurs par département
    long countByDepartement(String departement);

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);

    // Requête personnalisée : professeurs avec le nombre de réservations
    @Query("SELECT p, COUNT(r) as nbReservations FROM Professeur p " +
            "LEFT JOIN p.reservations r WHERE p.actif = true " +
            "GROUP BY p ORDER BY nbReservations DESC")
    List<Object[]> findProfesseursAvecNombreReservations();

    // Trouver les professeurs par bâtiment de département
    @Query("SELECT p FROM Professeur p WHERE p.departement IN " +
            "(SELECT d.nom FROM Departement d WHERE d.batiment = :batiment)")
    List<Professeur> findByBatimentDepartement(@Param("batiment") String batiment);
}
