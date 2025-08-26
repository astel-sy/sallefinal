package com.estm.controller;


import com.estm.controller.DTO.response.ReservationResponse;
import com.estm.controller.DTO.request.ReservationRequest;
import com.estm.controller.DTO.response.ApiResponse;
import com.estm.Entites.Reservation;
import com.estm.service.dao.ReservationService;
import com.estm.exception.ConflitException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ReservationResponse>> creerReservation(
            @Valid @RequestBody ReservationRequest reservationRequest) {

        try {
            Reservation reservation = convertToEntity(reservationRequest);
            Reservation nouvelleReservation = reservationService.creerReservation(reservation);
            ReservationResponse response = convertToResponse(nouvelleReservation);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Réservation créée avec succès", response));

        } catch (ConflitException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(ApiResponse.error(e.getMessage(), HttpStatus.CONFLICT.value()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ReservationResponse>> obtenirReservation(@PathVariable Long id) {
        Reservation reservation = reservationService.obtenirReservationParId(id);
        ReservationResponse response = convertToResponse(reservation);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReservationResponse>>> obtenirToutesReservations() {
        List<Reservation> reservations = reservationService.obtenirToutesReservations();
        List<ReservationResponse> responses = reservations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/salle/{salleId}")
    public ResponseEntity<ApiResponse<List<ReservationResponse>>> obtenirReservationsParSalle(
            @PathVariable Long salleId) {

        List<Reservation> reservations = reservationService.obtenirReservationsParSalle(salleId);
        List<ReservationResponse> responses = reservations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/professeur/{professeurId}")
    public ResponseEntity<ApiResponse<List<ReservationResponse>>> obtenirReservationsParProfesseur(
            @PathVariable Long professeurId) {

        List<Reservation> reservations = reservationService.obtenirReservationsParProfesseur(professeurId);
        List<ReservationResponse> responses = reservations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/periode")
    public ResponseEntity<ApiResponse<List<ReservationResponse>>> obtenirReservationsParPeriode(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {

        List<Reservation> reservations = reservationService.obtenirReservationsParPeriode(debut, fin);
        List<ReservationResponse> responses = reservations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @GetMapping("/disponibilite")
    public ResponseEntity<ApiResponse<Boolean>> verifierDisponibilite(
            @RequestParam Long salleId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {

        boolean disponible = reservationService.verifierDisponibiliteSalle(salleId, debut, fin);
        return ResponseEntity.ok(ApiResponse.success(disponible));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ReservationResponse>> mettreAJourReservation(
            @PathVariable Long id, @Valid @RequestBody ReservationRequest reservationRequest) {

        try {
            Reservation reservationDetails = convertToEntity(reservationRequest);
            Reservation reservationMaj = reservationService.mettreAJourReservation(id, reservationDetails);
            ReservationResponse response = convertToResponse(reservationMaj);

            return ResponseEntity.ok(ApiResponse.success("Réservation mise à jour avec succès", response));

        } catch (ConflitException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(ApiResponse.error(e.getMessage(), HttpStatus.CONFLICT.value()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> annulerReservation(@PathVariable Long id) {
        reservationService.annulerReservation(id);
        return ResponseEntity.ok(ApiResponse.success("Réservation annulée avec succès", null));
    }

    @PatchMapping("/{id}/confirmer")
    public ResponseEntity<ApiResponse<Void>> confirmerReservation(@PathVariable Long id) {
        reservationService.confirmerReservation(id);
        return ResponseEntity.ok(ApiResponse.success("Réservation confirmée avec succès", null));
    }

    // Méthodes de conversion
    private Reservation convertToEntity(ReservationRequest request) {
        Reservation reservation = new Reservation();
        // Note: Les relations Salle et Professeur seront gérées dans le service
        reservation.setNomCours(request.getNomCours());
        reservation.setDateDebut(request.getDateDebut());
        reservation.setDateFin(request.getDateFin());
        reservation.setDescription(request.getDescription());
        reservation.setTypeCours(request.getTypeCours());
        reservation.setNombreEtudiants(request.getNombreEtudiants());
        return reservation;
    }

    private ReservationResponse convertToResponse(Reservation reservation) {
        ReservationResponse response = new ReservationResponse();
        response.setId(reservation.getId());
        response.setNomSalle(reservation.getSalle().getNom());
        response.setNomProfesseur(reservation.getProfesseur().getNom());
        response.setNomCours(reservation.getNomCours());
        response.setDateDebut(reservation.getDateDebut());
        response.setDateFin(reservation.getDateFin());
        response.setDescription(reservation.getDescription());
        response.setTypeCours(reservation.getTypeCours());
        response.setNombreEtudiants(reservation.getNombreEtudiants());
        response.setStatut(reservation.getStatut());
        response.setDateCreation(reservation.getDateCreation());
        response.setDateModification(reservation.getDateModification());
        return response;
    }
}
