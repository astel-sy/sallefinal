package com.estm.service.implementation;


import com.estm.Entites.Salle;
import com.estm.service.dao.SalleService;

import com.estm.repository.SalleRepository;
import com.estm.exception.RessourceNonTrouveeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SalleServiceImpl implements SalleService {

    private final SalleRepository salleRepository;

    public SalleServiceImpl(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    @Override
    public Salle creerSalle(Salle salle) {
        if (existeSalleParNom(salle.getNom())) {
            throw new IllegalArgumentException("Une salle avec ce nom existe déjà");
        }
        return salleRepository.save(salle);
    }

    @Override
    public Salle mettreAJourSalle(Long id, Salle salleDetails) {
        Salle salle = obtenirSalleParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Salle non trouvée avec l'ID: " + id));

        // Vérifier si le nom est déjà utilisé par une autre salle
        if (!salle.getNom().equals(salleDetails.getNom()) &&
                existeSalleParNom(salleDetails.getNom())) {
            throw new IllegalArgumentException("Une salle avec ce nom existe déjà");
        }

        salle.setNom(salleDetails.getNom());
        salle.setCapacite(salleDetails.getCapacite());
        salle.setProjecteur(salleDetails.getProjecteur());
        salle.setOrdinateurs(salleDetails.getOrdinateurs());
        salle.setBatiment(salleDetails.getBatiment());
        salle.setEtage(salleDetails.getEtage());

        return salleRepository.save(salle);
    }

    @Override
    public List<Salle> obtenirToutesSalles() {
        return salleRepository.findAll();
    }

    @Override
    public Optional<Salle> obtenirSalleParId(Long id) {
        return salleRepository.findById(id);
    }

    @Override
    public List<Salle> obtenirSallesParCapaciteMin(Integer capaciteMin) {
        return salleRepository.findByCapaciteGreaterThanEqual(capaciteMin);
    }

    @Override
    public List<Salle> obtenirSallesAvecProjecteur() {
        return salleRepository.findByProjecteurTrue();
    }

    @Override
    public List<Salle> obtenirSallesAvecOrdinateurs() {
        return salleRepository.findByOrdinateursTrue();
    }

    @Override
    public List<Salle> obtenirSallesParBatiment(String batiment) {
        return salleRepository.findByBatiment(batiment);
    }

    @Override
    public List<Salle> obtenirSallesDisponibles() {
        return salleRepository.findByActiveTrue();
    }

    @Override
    public void supprimerSalle(Long id) {
        Salle salle = obtenirSalleParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Salle non trouvée avec l'ID: " + id));
        salleRepository.delete(salle);
    }

    @Override
    public void desactiverSalle(Long id) {
        Salle salle = obtenirSalleParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Salle non trouvée avec l'ID: " + id));
        salle.setActive(false);
        salleRepository.save(salle);
    }

    @Override
    public void activerSalle(Long id) {
        Salle salle = obtenirSalleParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Salle non trouvée avec l'ID: " + id));
        salle.setActive(true);
        salleRepository.save(salle);
    }

    @Override
    public boolean existeSalleParNom(String nom) {
        return salleRepository.findByNom(nom).isPresent();
    }
}