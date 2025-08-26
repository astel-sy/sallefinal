package com.estm.service.dao;



import com.estm.Entites.Reservation;
import com.estm.exception.ConflitException;
import com.estm.exception.RessourceNonTrouveeException;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservationService {

    Reservation creerReservation(Reservation reservation) throws ConflitException;

    Reservation mettreAJourReservation(Long id, Reservation reservationDetails)
            throws ConflitException, RessourceNonTrouveeException;

    List<Reservation> obtenirToutesReservations();

    Reservation obtenirReservationParId(Long id) throws RessourceNonTrouveeException;

    List<Reservation> obtenirReservationsParSalle(Long salleId);

    List<Reservation> obtenirReservationsParProfesseur(Long professeurId);

    List<Reservation> obtenirReservationsParPeriode(LocalDateTime debut, LocalDateTime fin);

    List<Reservation> obtenirReservationsConflits(Long salleId, LocalDateTime debut, LocalDateTime fin);

    void annulerReservation(Long id) throws RessourceNonTrouveeException;

    void confirmerReservation(Long id) throws RessourceNonTrouveeException;

    List<Reservation> obtenirReservationsEnAttente();

    boolean verifierDisponibiliteSalle(Long salleId, LocalDateTime debut, LocalDateTime fin);

    List<Reservation> obtenirHistoriqueReservationsSalle(Long salleId, LocalDateTime dateDebut, LocalDateTime dateFin);
}