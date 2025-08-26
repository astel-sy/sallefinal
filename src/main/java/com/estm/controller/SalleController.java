package com.estm.controller;

import com.estm.controller.DTO.response.SalleResponse;
import com.estm.controller.DTO.request.SalleRequest;
import com.estm.controller.DTO.response.ApiResponse;
import com.estm.Entites.Salle;
import com.estm.service.dao.SalleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/salles")
@CrossOrigin(origins = "*")
public class SalleController {

    private final SalleService salleService;

    public SalleController(SalleService salleService) {
        this.salleService = salleService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SalleResponse>> creerSalle(@Valid @RequestBody SalleRequest salleRequest) {
        Salle salle = convertToEntity(salleRequest);
        Salle nouvelleSalle = salleService.creerSalle(salle);
        SalleResponse response = convertToResponse(nouvelleSalle);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Salle créée avec succès", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SalleResponse>> obtenirSalle(@PathVariable Long id) {
        Salle salle = salleService.obtenirSalleParId(id)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée avec l'ID: " + id));

        SalleResponse response = convertToResponse(salle);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SalleResponse>>> obtenirToutesSalles() {
        List<Salle> salles = salleService.obtenirToutesSalles();
        List<SalleResponse> responses = salles.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/disponibles")
    public ResponseEntity<ApiResponse<List<SalleResponse>>> obtenirSallesDisponibles() {
        List<Salle> salles = salleService.obtenirSallesDisponibles();
        List<SalleResponse> responses = salles.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/capacite/{capaciteMin}")
    public ResponseEntity<ApiResponse<List<SalleResponse>>> obtenirSallesParCapacite(@PathVariable Integer capaciteMin) {
        List<Salle> salles = salleService.obtenirSallesParCapaciteMin(capaciteMin);
        List<SalleResponse> responses = salles.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/projecteur")
    public ResponseEntity<ApiResponse<List<SalleResponse>>> obtenirSallesAvecProjecteur() {
        List<Salle> salles = salleService.obtenirSallesAvecProjecteur();
        List<SalleResponse> responses = salles.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SalleResponse>> mettreAJourSalle(
            @PathVariable Long id, @Valid @RequestBody SalleRequest salleRequest) {

        Salle salleDetails = convertToEntity(salleRequest);
        Salle salleMaj = salleService.mettreAJourSalle(id, salleDetails);
        SalleResponse response = convertToResponse(salleMaj);

        return ResponseEntity.ok(ApiResponse.success("Salle mise à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerSalle(@PathVariable Long id) {
        salleService.supprimerSalle(id);
        return ResponseEntity.ok(ApiResponse.success("Salle supprimée avec succès", null));
    }

    @PatchMapping("/{id}/desactiver")
    public ResponseEntity<ApiResponse<Void>> desactiverSalle(@PathVariable Long id) {
        salleService.desactiverSalle(id);
        return ResponseEntity.ok(ApiResponse.success("Salle désactivée avec succès", null));
    }

    @PatchMapping("/{id}/activer")
    public ResponseEntity<ApiResponse<Void>> activerSalle(@PathVariable Long id) {
        salleService.activerSalle(id);
        return ResponseEntity.ok(ApiResponse.success("Salle activée avec succès", null));
    }

    // Méthodes de conversion
    private Salle convertToEntity(SalleRequest request) {
        Salle salle = new Salle();
        salle.setNom(request.getNom());
        salle.setCapacite(request.getCapacite());
        salle.setProjecteur(request.getProjecteur());
        salle.setOrdinateurs(request.getOrdinateurs());
        salle.setBatiment(request.getBatiment());
        salle.setEtage(request.getEtage());
        salle.setActive(request.getActive());
        return salle;
    }

    private SalleResponse convertToResponse(Salle salle) {
        SalleResponse response = new SalleResponse();
        response.setId(salle.getId());
        response.setNom(salle.getNom());
        response.setCapacite(salle.getCapacite());
        response.setProjecteur(salle.getProjecteur());
        response.setOrdinateurs(salle.getOrdinateurs());
        response.setBatiment(salle.getBatiment());
        response.setEtage(salle.getEtage());
        response.setActive(salle.getActive());
        return response;
    }
}
