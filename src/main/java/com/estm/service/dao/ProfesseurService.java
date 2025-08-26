package com.estm.service.dao;



import com.estm.Entites.Professeur;
import java.util.List;
import java.util.Optional;

public interface ProfesseurService {

    Professeur creerProfesseur(Professeur professeur);

    Professeur mettreAJourProfesseur(Long id, Professeur professeurDetails);

    List<Professeur> obtenirTousProfesseurs();

    Optional<Professeur> obtenirProfesseurParId(Long id);

    Professeur obtenirProfesseurParEmail(String email);

    List<Professeur> obtenirProfesseursParDepartement(String departement);

    List<Professeur> obtenirProfesseursActifs();

    void supprimerProfesseur(Long id);

    void desactiverProfesseur(Long id);

    void activerProfesseur(Long id);

    boolean existeProfesseurParEmail(String email);

    long compterProfesseursActifs();
}