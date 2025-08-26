package com.estm.controller;

import com.estm.controller.DTO.response.DepartementResponse;
import com.estm.controller.DTO.request.DepartementRequest;
import com.estm.controller.DTO.response.ApiResponse;
import com.estm.Entites.Departement;
import com.estm.service.dao.DepartementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/departements")
@CrossOrigin(origins = "*")
public class DepartementController {

    private final DepartementService departementService;

    public DepartementController(DepartementService departementService) {
        this.departementService = departementService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DepartementResponse>> creerDepartement(
            @Valid @RequestBody DepartementRequest departementRequest) {

        Departement departement = convertToEntity(departementRequest);
        Departement nouveauDepartement = departementService.creerDepartement(departement);
        DepartementResponse response = convertToResponse(nouveauDepartement);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Département créé avec succès", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartementResponse>> obtenirDepartement(@PathVariable Long id) {
        Departement departement = departementService.obtenirDepartementParId(id)
                .orElseThrow(() -> new RuntimeException("Département non trouvé avec l'ID: " + id));

        DepartementResponse response = convertToResponse(departement);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartementResponse>>> obtenirTousDepartements() {
        List<Departement> departements = departementService.obtenirTousDepartements();
        List<DepartementResponse> responses = departements.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/actifs")
    public ResponseEntity<ApiResponse<List<DepartementResponse>>> obtenirDepartementsActifs() {
        List<Departement> departements = departementService.obtenirDepartementsActifs();
        List<DepartementResponse> responses = departements.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<DepartementResponse>> obtenirDepartementParCode(@PathVariable String code) {
        Departement departement = departementService.obtenirDepartementParCode(code);
        DepartementResponse response = convertToResponse(departement);

        return ResponseEntity.ok(ApiResponse.success(response));
    }
/***
    @GetMapping("/nom/{nom}")
    public ResponseEntity<ApiResponse<DepartementResponse>> obtenirDepartementParNom(@PathVariable String nom) {
        Departement departement = departementService.obtenirDepartementParNom(nom);
        DepartementResponse response = convertToResponse(departement);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/batiment/{batiment}")
    public ResponseEntity<ApiResponse<List<DepartementResponse>>> obtenirDepartementsParBatiment(
            @PathVariable String batiment) {

        List<Departement> departements = departementService.obtenirDepartementsParBatiment(batiment);
        List<DepartementResponse> responses = departements.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }***/

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartementResponse>> mettreAJourDepartement(
            @PathVariable Long id, @Valid @RequestBody DepartementRequest departementRequest) {

        Departement departementDetails = convertToEntity(departementRequest);
        Departement departementMaj = departementService.mettreAJourDepartement(id, departementDetails);
        DepartementResponse response = convertToResponse(departementMaj);

        return ResponseEntity.ok(ApiResponse.success("Département mis à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerDepartement(@PathVariable Long id) {
        departementService.supprimerDepartement(id);
        return ResponseEntity.ok(ApiResponse.success("Département supprimé avec succès", null));
    }

    @PatchMapping("/{id}/desactiver")
    public ResponseEntity<ApiResponse<Void>> desactiverDepartement(@PathVariable Long id) {
        departementService.desactiverDepartement(id);
        return ResponseEntity.ok(ApiResponse.success("Département désactivé avec succès", null));
    }

    @PatchMapping("/{id}/activer")
    public ResponseEntity<ApiResponse<Void>> activerDepartement(@PathVariable Long id) {
        departementService.activerDepartement(id);
        return ResponseEntity.ok(ApiResponse.success("Département activé avec succès", null));
    }

    @GetMapping("/{id}/statistiques/professeurs")
    public ResponseEntity<ApiResponse<Integer>> compterProfesseursParDepartement(@PathVariable Long id) {
        long count = departementService.compterProfesseursParDepartement(id);
        return ResponseEntity.ok(ApiResponse.success((int) count));
    }

    // Méthodes de conversion
    private Departement convertToEntity(DepartementRequest request) {
        Departement departement = new Departement();
        departement.setNom(request.getNom());
        departement.setCode(request.getCode());
        departement.setDescription(request.getDescription());
        departement.setBatiment(request.getBatiment());
        departement.setActif(request.getActif());
        return departement;
    }

    private DepartementResponse convertToResponse(Departement departement) {
        DepartementResponse response = new DepartementResponse();
        response.setId(departement.getId());
        response.setNom(departement.getNom());
        response.setCode(departement.getCode());
        response.setDescription(departement.getDescription());
        response.setBatiment(departement.getBatiment());
        response.setActif(departement.getActif());
        response.setNombreProfesseurs(departement.getProfesseurs() != null ? departement.getProfesseurs().size() : 0);
        return response;
    }
}