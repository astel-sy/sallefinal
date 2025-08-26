package com.estm.service.implementation;


import com.estm.service.dao.ProfesseurService;
import com.estm.Entites.Professeur;

import com.estm.repository.ProfesseurRepository;
import com.estm.exception.RessourceNonTrouveeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProfesseurServiceImpl implements ProfesseurService {

    private final ProfesseurRepository professeurRepository;

    public ProfesseurServiceImpl(ProfesseurRepository professeurRepository) {
        this.professeurRepository = professeurRepository;
    }

    @Override
    public Professeur creerProfesseur(Professeur professeur) {
        if (existeProfesseurParEmail(professeur.getEmail())) {
            throw new IllegalArgumentException("Un professeur avec cet email existe déjà");
        }
        return professeurRepository.save(professeur);
    }

    @Override
    public Professeur mettreAJourProfesseur(Long id, Professeur professeurDetails) {
        Professeur professeur = obtenirProfesseurParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Professeur non trouvé avec l'ID: " + id));

        // Vérifier si l'email est déjà utilisé par un autre professeur
        if (!professeur.getEmail().equals(professeurDetails.getEmail()) &&
                existeProfesseurParEmail(professeurDetails.getEmail())) {
            throw new IllegalArgumentException("Un professeur avec cet email existe déjà");
        }

        professeur.setNom(professeurDetails.getNom());
        professeur.setPrenom(professeurDetails.getPrenom());
        professeur.setEmail(professeurDetails.getEmail());
        professeur.setDepartement(professeurDetails.getDepartement());
        professeur.setTelephone(professeurDetails.getTelephone());

        return professeurRepository.save(professeur);
    }

    @Override
    public List<Professeur> obtenirTousProfesseurs() {
        return professeurRepository.findAll();
    }

    @Override
    public Optional<Professeur> obtenirProfesseurParId(Long id) {
        return professeurRepository.findById(id);
    }

    @Override
    public Professeur obtenirProfesseurParEmail(String email) {
        return professeurRepository.findByEmail(email)
                .orElseThrow(() -> new RessourceNonTrouveeException("Professeur non trouvé avec l'email: " + email));
    }

    @Override
    public List<Professeur> obtenirProfesseursParDepartement(String departement) {
        return professeurRepository.findByDepartement(departement);
    }

    @Override
    public List<Professeur> obtenirProfesseursActifs() {
        return professeurRepository.findByActifTrue();
    }

    @Override
    public void supprimerProfesseur(Long id) {
        Professeur professeur = obtenirProfesseurParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Professeur non trouvé avec l'ID: " + id));
        professeurRepository.delete(professeur);
    }

    @Override
    public void desactiverProfesseur(Long id) {
        Professeur professeur = obtenirProfesseurParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Professeur non trouvé avec l'ID: " + id));
        professeur.setActif(false);
        professeurRepository.save(professeur);
    }

    @Override
    public void activerProfesseur(Long id) {
        Professeur professeur = obtenirProfesseurParId(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Professeur non trouvé avec l'ID: " + id));
        professeur.setActif(true);
        professeurRepository.save(professeur);
    }

    @Override
    public boolean existeProfesseurParEmail(String email) {
        return professeurRepository.findByEmail(email).isPresent();
    }

    @Override
    public long compterProfesseursActifs() {
        return professeurRepository.countByActifTrue();
    }
}
