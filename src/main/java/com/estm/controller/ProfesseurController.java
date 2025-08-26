package com.estm.controller;

import com.estm.controller.DTO.response.ProfesseurResponse;
import com.estm.controller.DTO.request.ProfesseurRequest;
import com.estm.controller.DTO.response.ApiResponse;
import com.estm.Entites.Professeur;
import com.estm.service.dao.ProfesseurService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/professeurs")
@CrossOrigin(origins = "*")
public class ProfesseurController {

    private final ProfesseurService professeurService;

    public ProfesseurController(ProfesseurService professeurService) {
        this.professeurService = professeurService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProfesseurResponse>> creerProfesseur(
            @Valid @RequestBody ProfesseurRequest professeurRequest) {

        Professeur professeur = convertToEntity(professeurRequest);
        Professeur nouveauProfesseur = professeurService.creerProfesseur(professeur);
        ProfesseurResponse response = convertToResponse(nouveauProfesseur);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Professeur créé avec succès", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProfesseurResponse>> obtenirProfesseur(@PathVariable Long id) {
        Professeur professeur = professeurService.obtenirProfesseurParId(id)
                .orElseThrow(() -> new RuntimeException("Professeur non trouvé avec l'ID: " + id));

        ProfesseurResponse response = convertToResponse(professeur);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProfesseurResponse>>> obtenirTousProfesseurs() {
        List<Professeur> professeurs = professeurService.obtenirTousProfesseurs();
        List<ProfesseurResponse> responses = professeurs.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/actifs")
    public ResponseEntity<ApiResponse<List<ProfesseurResponse>>> obtenirProfesseursActifs() {
        List<Professeur> professeurs = professeurService.obtenirProfesseursActifs();
        List<ProfesseurResponse> responses = professeurs.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/departement/{departement}")
    public ResponseEntity<ApiResponse<List<ProfesseurResponse>>> obtenirProfesseursParDepartement(
            @PathVariable String departement) {

        List<Professeur> professeurs = professeurService.obtenirProfesseursParDepartement(departement);
        List<ProfesseurResponse> responses = professeurs.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<ProfesseurResponse>> obtenirProfesseurParEmail(@PathVariable String email) {
        Professeur professeur = professeurService.obtenirProfesseurParEmail(email);
        ProfesseurResponse response = convertToResponse(professeur);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProfesseurResponse>> mettreAJourProfesseur(
            @PathVariable Long id, @Valid @RequestBody ProfesseurRequest professeurRequest) {

        Professeur professeurDetails = convertToEntity(professeurRequest);
        Professeur professeurMaj = professeurService.mettreAJourProfesseur(id, professeurDetails);
        ProfesseurResponse response = convertToResponse(professeurMaj);

        return ResponseEntity.ok(ApiResponse.success("Professeur mis à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerProfesseur(@PathVariable Long id) {
        professeurService.supprimerProfesseur(id);
        return ResponseEntity.ok(ApiResponse.success("Professeur supprimé avec succès", null));
    }

    @PatchMapping("/{id}/desactiver")
    public ResponseEntity<ApiResponse<Void>> desactiverProfesseur(@PathVariable Long id) {
        professeurService.desactiverProfesseur(id);
        return ResponseEntity.ok(ApiResponse.success("Professeur désactivé avec succès", null));
    }

    @PatchMapping("/{id}/activer")
    public ResponseEntity<ApiResponse<Void>> activerProfesseur(@PathVariable Long id) {
        professeurService.activerProfesseur(id);
        return ResponseEntity.ok(ApiResponse.success("Professeur activé avec succès", null));
    }

    // Méthodes de conversion
    private Professeur convertToEntity(ProfesseurRequest request) {
        Professeur professeur = new Professeur();
        professeur.setNom(request.getNom());
        professeur.setPrenom(request.getPrenom());
        professeur.setEmail(request.getEmail());
        professeur.setDepartement(request.getDepartement());
        professeur.setTelephone(request.getTelephone());
        professeur.setActif(request.getActif());
        return professeur;
    }

    private ProfesseurResponse convertToResponse(Professeur professeur) {
        ProfesseurResponse response = new ProfesseurResponse();
        response.setId(professeur.getId());
        response.setNom(professeur.getNom());
        response.setPrenom(professeur.getPrenom());
        response.setEmail(professeur.getEmail());
        response.setDepartement(professeur.getDepartement());
        response.setTelephone(professeur.getTelephone());
        response.setActif(professeur.getActif());
        response.setNomComplet(professeur.getNom());
        return response;
    }
}