package com.estm.controller;

import com.estm.controller.DTO.response.BatimentResponse;
import com.estm.controller.DTO.request.BatimentRequest;
import com.estm.controller.DTO.response.ApiResponse;
import com.estm.Entites.Batiment;
import com.estm.service.dao.BatimentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/batiments")
@CrossOrigin(origins = "*")
public class BatimentController {

    private final BatimentService batimentService;

    public BatimentController(BatimentService batimentService) {
        this.batimentService = batimentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BatimentResponse>> creerBatiment(
            @Valid @RequestBody BatimentRequest batimentRequest) {

        Batiment batiment = convertToEntity(batimentRequest);
        Batiment nouveauBatiment = batimentService.creerBatiment(batiment);
        BatimentResponse response = convertToResponse(nouveauBatiment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Bâtiment créé avec succès", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BatimentResponse>> obtenirBatiment(@PathVariable Long id) {
        Batiment batiment = batimentService.obtenirBatimentParId(id)
                .orElseThrow(() -> new RuntimeException("Bâtiment non trouvé avec l'ID: " + id));

        BatimentResponse response = convertToResponse(batiment);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BatimentResponse>>> obtenirTousBatiments() {
        List<Batiment> batiments = batimentService.obtenirTousBatiments();
        List<BatimentResponse> responses = batiments.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/actifs")
    public ResponseEntity<ApiResponse<List<BatimentResponse>>> obtenirBatimentsActifs() {
        List<Batiment> batiments = batimentService.obtenirBatimentsActifs();
        List<BatimentResponse> responses = batiments.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<BatimentResponse>> obtenirBatimentParCode(@PathVariable String code) {
        Batiment batiment = batimentService.obtenirBatimentParCode(code);
        BatimentResponse response = convertToResponse(batiment);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/nom/{nom}")
    public ResponseEntity<ApiResponse<BatimentResponse>> obtenirBatimentParNom(@PathVariable String nom) {
        Batiment batiment = batimentService.obtenirBatimentParNom(nom);
        BatimentResponse response = convertToResponse(batiment);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

   /*** @GetMapping("/etages/{etagesMin}")
    public ResponseEntity<ApiResponse<List<BatimentResponse>>> obtenirBatimentsParEtagesMin(
            @PathVariable Integer etagesMin) {

        List<Batiment> batiments = batimentService.obtenirBatimentsParEtagesMin(etagesMin);
        List<BatimentResponse> responses = batiments.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/disponibles")
    public ResponseEntity<ApiResponse<List<BatimentResponse>>> obtenirBatimentsAvecSallesDisponibles(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {

        List<Batiment> batiments = batimentService.obtenirBatimentsAvecSallesDisponibles(debut, fin);
        List<BatimentResponse> responses = batiments.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }
    ***/
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BatimentResponse>> mettreAJourBatiment(
            @PathVariable Long id, @Valid @RequestBody BatimentRequest batimentRequest) {

        Batiment batimentDetails = convertToEntity(batimentRequest);
        Batiment batimentMaj = batimentService.mettreAJourBatiment(id, batimentDetails);
        BatimentResponse response = convertToResponse(batimentMaj);

        return ResponseEntity.ok(ApiResponse.success("Bâtiment mis à jour avec succès", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerBatiment(@PathVariable Long id) {
        batimentService.supprimerBatiment(id);
        return ResponseEntity.ok(ApiResponse.success("Bâtiment supprimé avec succès", null));
    }

    @PatchMapping("/{id}/desactiver")
    public ResponseEntity<ApiResponse<Void>> desactiverBatiment(@PathVariable Long id) {
        batimentService.desactiverBatiment(id);
        return ResponseEntity.ok(ApiResponse.success("Bâtiment désactivé avec succès", null));
    }

    @PatchMapping("/{id}/activer")
    public ResponseEntity<ApiResponse<Void>> activerBatiment(@PathVariable Long id) {
        batimentService.activerBatiment(id);
        return ResponseEntity.ok(ApiResponse.success("Bâtiment activé avec succès", null));
    }

    @GetMapping("/{id}/statistiques/salles")
    public ResponseEntity<ApiResponse<Integer>> compterSallesParBatiment(@PathVariable Long id) {
        long count = batimentService.compterSallesParBatiment(id);
        return ResponseEntity.ok(ApiResponse.success((int) count));
    }

    @GetMapping("/{id}/statistiques/salles-actives")
    public ResponseEntity<ApiResponse<Integer>> compterSallesActivesParBatiment(@PathVariable Long id) {
        long count = batimentService.compterSallesActivesParBatiment(id);
        return ResponseEntity.ok(ApiResponse.success((int) count));
    }

    // Méthodes de conversion
    private Batiment convertToEntity(BatimentRequest request) {
        Batiment batiment = new Batiment();
        batiment.setNom(request.getNom());
        batiment.setCode(request.getCode());
        batiment.setAdresse(request.getAdresse());
        batiment.setNombreEtages(request.getNombreEtages());
        batiment.setDescription(request.getDescription());
        batiment.setActif(request.getActif());
        return batiment;
    }

    private BatimentResponse convertToResponse(Batiment batiment) {
        BatimentResponse response = new BatimentResponse();
        response.setId(batiment.getId());
        response.setNom(batiment.getNom());
        response.setCode(batiment.getCode());
        response.setAdresse(batiment.getAdresse());
        response.setNombreEtages(batiment.getNombreEtages());
        response.setDescription(batiment.getDescription());
        response.setActif(batiment.getActif());
        response.setNombreSalles(batiment.getSalles() != null ? batiment.getSalles().size() : 0);
        response.setNombreSallesActives(batiment.getSalles() != null ?
                (int) batiment.getSalles().stream().filter(salle -> salle.getActive()).count() : 0);
        return response;
    }
}