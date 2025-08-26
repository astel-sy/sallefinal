package com.estm.service.implementation;

import com.estm.service.dao.DepartementService;
import com.estm.Entites.Departement;
import com.estm.repository.DepartementRepository;
import com.estm.exception.RessourceNonTrouveeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DepartementServiceImpl implements DepartementService {

    private final DepartementRepository departementRepository;

    public DepartementServiceImpl(DepartementRepository departementRepository) {
        this.departementRepository = departementRepository;
    }

    @Override
    public Departement creerDepartement(Departement departement) {
        if (existeDepartementParCode(departement.getCode())) {
            throw new IllegalArgumentException("Un département avec ce code existe déjà");
        }
        if (existeDepartementParNom(departement.getNom())) {
            throw new IllegalArgumentException("Un département avec ce nom existe déjà");
        }
        return departementRepository.save(departement);
    }

    @Override
    public Departement mettreAJourDepartement(Long id, Departement departementDetails) {
        Departement departement = obtenirDepartementParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec l'ID: " + id));

        // Vérifier les contraintes d'unicité
        if (!departement.getCode().equals(departementDetails.getCode()) &&
                existeDepartementParCode(departementDetails.getCode())) {
            throw new IllegalArgumentException("Un département avec ce code existe déjà");
        }
        if (!departement.getNom().equals(departementDetails.getNom()) &&
                existeDepartementParNom(departementDetails.getNom())) {
            throw new IllegalArgumentException("Un département avec ce nom existe déjà");
        }

        departement.setNom(departementDetails.getNom());
        departement.setCode(departementDetails.getCode());
        departement.setDescription(departementDetails.getDescription());
        departement.setBatiment(departementDetails.getBatiment());

        return departementRepository.save(departement);
    }

    @Override
    public List<Departement> obtenirTousDepartements() {
        return departementRepository.findAll();
    }

    @Override
    public Optional<Departement> obtenirDepartementParId(Long id) {
        return departementRepository.findById(id);
    }

    @Override
    public Departement obtenirDepartementParCode(String code) {
        return departementRepository.findByCode(code)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec le code: " + code));
    }

    @Override
    public Departement obtenirDepartementParNom(String nom) {
        return departementRepository.findByNom(nom)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec le nom: " + nom));
    }

    @Override
    public List<Departement> obtenirDepartementsActifs() {
        return departementRepository.findByActifTrue();
    }

    @Override
    public void supprimerDepartement(Long id) {
        Departement departement = obtenirDepartementParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec l'ID: " + id));
        departementRepository.delete(departement);
    }

    @Override
    public void desactiverDepartement(Long id) {
        Departement departement = obtenirDepartementParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec l'ID: " + id));
        departement.setActif(false);
        departementRepository.save(departement);
    }

    @Override
    public void activerDepartement(Long id) {
        Departement departement = obtenirDepartementParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec l'ID: " + id));
        departement.setActif(true);
        departementRepository.save(departement);
    }

    @Override
    public boolean existeDepartementParCode(String code) {
        return departementRepository.findByCode(code).isPresent();
    }

    @Override
    public boolean existeDepartementParNom(String nom) {
        return departementRepository.findByNom(nom).isPresent();
    }

    @Override
    public long compterProfesseursParDepartement(Long departementId) {
        Departement departement = obtenirDepartementParId(departementId)
                .orElseThrow(() -> new RessourceNonTrouveeException("Département non trouvé avec l'ID: " + departementId));
        return departement.getProfesseurs().size();
    }
}
