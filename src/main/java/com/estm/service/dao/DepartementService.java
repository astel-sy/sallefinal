package com.estm.service.dao;


import com.estm.Entites.Departement;
import java.util.List;
import java.util.Optional;

public interface DepartementService {

    Departement creerDepartement(Departement departement);

    Departement mettreAJourDepartement(Long id, Departement departementDetails);

    List<Departement> obtenirTousDepartements();

    Optional<Departement> obtenirDepartementParId(Long id);

    Departement obtenirDepartementParCode(String code);

    Departement obtenirDepartementParNom(String nom);

    List<Departement> obtenirDepartementsActifs();

    void supprimerDepartement(Long id);

    void desactiverDepartement(Long id);

    void activerDepartement(Long id);

    boolean existeDepartementParCode(String code);

    boolean existeDepartementParNom(String nom);

    long compterProfesseursParDepartement(Long departementId);
}