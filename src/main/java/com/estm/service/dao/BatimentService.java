package com.estm.service.dao;

import com.estm.Entites.Batiment;
import java.util.List;
import java.util.Optional;

public interface BatimentService {

    Batiment creerBatiment(Batiment batiment);

    Batiment mettreAJourBatiment(Long id, Batiment batimentDetails);

    List<Batiment> obtenirTousBatiments();

    Optional<Batiment> obtenirBatimentParId(Long id);

    Batiment obtenirBatimentParCode(String code);

    Batiment obtenirBatimentParNom(String nom);

    List<Batiment> obtenirBatimentsActifs();

    void supprimerBatiment(Long id);

    void desactiverBatiment(Long id);

    void activerBatiment(Long id);

    boolean existeBatimentParCode(String code);

    boolean existeBatimentParNom(String nom);

    long compterSallesParBatiment(Long batimentId);

    long compterSallesActivesParBatiment(Long batimentId);
}
