package com.estm.service.dao;


import com.estm.Entites.Salle;
import java.util.List;
import java.util.Optional;

public interface SalleService {

    Salle creerSalle(Salle salle);

    Salle mettreAJourSalle(Long id, Salle salleDetails);

    List<Salle> obtenirToutesSalles();

    Optional<Salle> obtenirSalleParId(Long id);

    List<Salle> obtenirSallesParCapaciteMin(Integer capaciteMin);

    List<Salle> obtenirSallesAvecProjecteur();

    List<Salle> obtenirSallesAvecOrdinateurs();

    List<Salle> obtenirSallesParBatiment(String batiment);

    List<Salle> obtenirSallesDisponibles();

    void supprimerSalle(Long id);

    void desactiverSalle(Long id);

    void activerSalle(Long id);

    boolean existeSalleParNom(String nom);
}
