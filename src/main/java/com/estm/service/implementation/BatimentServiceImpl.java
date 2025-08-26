package com.estm.service.implementation;

import com.estm.service.dao.BatimentService;
import com.estm.Entites.Batiment;
import com.estm.repository.BatimentRepository;
import com.estm.exception.RessourceNonTrouveeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BatimentServiceImpl implements BatimentService {

    private final BatimentRepository batimentRepository;

    public BatimentServiceImpl(BatimentRepository batimentRepository) {
        this.batimentRepository = batimentRepository;
    }

    @Override
    public Batiment creerBatiment(Batiment batiment) {
        if (existeBatimentParCode(batiment.getCode())) {
            throw new IllegalArgumentException("Un bâtiment avec ce code existe déjà");
        }
        if (existeBatimentParNom(batiment.getNom())) {
            throw new IllegalArgumentException("Un bâtiment avec ce nom existe déjà");
        }
        return batimentRepository.save(batiment);
    }

    @Override
    public Batiment mettreAJourBatiment(Long id, Batiment batimentDetails) {
        Batiment batiment = obtenirBatimentParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec l'ID: " + id));

        // Vérifier les contraintes d'unicité
        if (!batiment.getCode().equals(batimentDetails.getCode()) &&
                existeBatimentParCode(batimentDetails.getCode())) {
            throw new IllegalArgumentException("Un bâtiment avec ce code existe déjà");
        }
        if (!batiment.getNom().equals(batimentDetails.getNom()) &&
                existeBatimentParNom(batimentDetails.getNom())) {
            throw new IllegalArgumentException("Un bâtiment avec ce nom existe déjà");
        }

        batiment.setNom(batimentDetails.getNom());
        batiment.setCode(batimentDetails.getCode());
        batiment.setAdresse(batimentDetails.getAdresse());
        batiment.setNombreEtages(batimentDetails.getNombreEtages());
        batiment.setDescription(batimentDetails.getDescription());

        return batimentRepository.save(batiment);
    }

    @Override
    public List<Batiment> obtenirTousBatiments() {
        return batimentRepository.findAll();
    }

    @Override
    public Optional<Batiment> obtenirBatimentParId(Long id) {
        return batimentRepository.findById(id);
    }

    @Override
    public Batiment obtenirBatimentParCode(String code) {
        return batimentRepository.findByCode(code)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec le code: " + code));
    }

    @Override
    public Batiment obtenirBatimentParNom(String nom) {
        return batimentRepository.findByNom(nom)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec le nom: " + nom));
    }

    @Override
    public List<Batiment> obtenirBatimentsActifs() {
        return batimentRepository.findByActifTrue();
    }

    @Override
    public void supprimerBatiment(Long id) {
        Batiment batiment = obtenirBatimentParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec l'ID: " + id));
        batimentRepository.delete(batiment);
    }

    @Override
    public void desactiverBatiment(Long id) {
        Batiment batiment = obtenirBatimentParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec l'ID: " + id));
        batiment.setActif(false);
        batimentRepository.save(batiment);
    }

    @Override
    public void activerBatiment(Long id) {
        Batiment batiment = obtenirBatimentParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec l'ID: " + id));
        batiment.setActif(true);
        batimentRepository.save(batiment);
    }

    @Override
    public boolean existeBatimentParCode(String code) {
        return batimentRepository.findByCode(code).isPresent();
    }

    @Override
    public boolean existeBatimentParNom(String nom) {
        return batimentRepository.findByNom(nom).isPresent();
    }

    @Override
    public long compterSallesParBatiment(Long batimentId) {
        Batiment batiment = obtenirBatimentParId(batimentId)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec l'ID: " + batimentId));
        return batiment.getSalles().size();
    }

    @Override
    public long compterSallesActivesParBatiment(Long batimentId) {
        Batiment batiment = obtenirBatimentParId(batimentId)
                .orElseThrow(() -> new RessourceNonTrouveeException("Bâtiment non trouvé avec l'ID: " + batimentId));
        return batiment.getSalles().stream().filter(salle -> salle.getActive()).count();
    }
}
