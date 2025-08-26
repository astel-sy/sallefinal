package com.estm.service.implementation;

import com.estm.service.dao.ReservationService;
import com.estm.Entites.Reservation;
import com.estm.Entites.Salle;


import com.estm.repository.ReservationRepository;
import com.estm.repository.SalleRepository;
import com.estm.repository.ProfesseurRepository;
import com.estm.exception.ConflitException;
import com.estm.exception.RessourceNonTrouveeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final SalleRepository salleRepository;
    private final ProfesseurRepository professeurRepository;

    public ReservationServiceImpl(ReservationRepository reservationRepository,
                                  SalleRepository salleRepository,
                                  ProfesseurRepository professeurRepository) {
        this.reservationRepository = reservationRepository;
        this.salleRepository = salleRepository;
        this.professeurRepository = professeurRepository;
    }

    @Override
    public Reservation creerReservation(Reservation reservation) throws ConflitException {
        // Vérifier la disponibilité de la salle
        if (!verifierDisponibiliteSalle(reservation.getSalle().getId(),
                reservation.getDateDebut(),
                reservation.getDateFin())) {
            throw new ConflitException("La salle n'est pas disponible pendant cette période");
        }

        // Vérifier que la salle est active
        if (!reservation.getSalle().getActive()) {
            throw new IllegalArgumentException("La salle n'est pas active");
        }

        // Vérifier que le professeur est actif
        if (!reservation.getProfesseur().getActif()) {
            throw new IllegalArgumentException("Le professeur n'est pas actif");
        }

        reservation.setStatut("CONFIRME");
        reservation.setDateCreation(LocalDateTime.now());

        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation mettreAJourReservation(Long id, Reservation reservationDetails)
            throws ConflitException, RessourceNonTrouveeException {

        Reservation reservation = obtenirReservationParId(id);

        // Vérifier si la salle a changé ou les dates ont changé
        boolean salleChangee = !reservation.getSalle().getId().equals(reservationDetails.getSalle().getId());
        boolean datesChangees = !reservation.getDateDebut().equals(reservationDetails.getDateDebut()) ||
                !reservation.getDateFin().equals(reservationDetails.getDateFin());

        if (salleChangee || datesChangees) {
            if (!verifierDisponibiliteSalle(reservationDetails.getSalle().getId(),
                    reservationDetails.getDateDebut(),
                    reservationDetails.getDateFin())) {
                throw new ConflitException("La salle n'est pas disponible pendant cette période");
            }
        }

        reservation.setSalle(reservationDetails.getSalle());
        reservation.setProfesseur(reservationDetails.getProfesseur());
        reservation.setDateDebut(reservationDetails.getDateDebut());
        reservation.setDateFin(reservationDetails.getDateFin());
        reservation.setNomCours(reservationDetails.getNomCours());
        reservation.setDescription(reservationDetails.getDescription());
        reservation.setTypeCours(reservationDetails.getTypeCours());
        reservation.setNombreEtudiants(reservationDetails.getNombreEtudiants());
        reservation.setDateModification(LocalDateTime.now());

        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> obtenirToutesReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation obtenirReservationParId(Long id) throws RessourceNonTrouveeException {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RessourceNonTrouveeException("Réservation non trouvée avec l'ID: " + id));
    }

    @Override
    public List<Reservation> obtenirReservationsParSalle(Long salleId) {
        return reservationRepository.findBySalleId(salleId);
    }

    @Override
    public List<Reservation> obtenirReservationsParProfesseur(Long professeurId) {
        return reservationRepository.findByProfesseurId(professeurId);
    }

    @Override
    public List<Reservation> obtenirReservationsParPeriode(LocalDateTime debut, LocalDateTime fin) {
        return reservationRepository.findByDateDebutBetween(debut, fin);
    }

    @Override
    public List<Reservation> obtenirReservationsConflits(Long salleId, LocalDateTime debut, LocalDateTime fin) {
        return reservationRepository.findConflictingReservations(salleId, debut, fin);
    }

    @Override
    public void annulerReservation(Long id) throws RessourceNonTrouveeException {
        Reservation reservation = obtenirReservationParId(id);
        reservation.setStatut("ANNULE");
        reservation.setDateModification(LocalDateTime.now());
        reservationRepository.save(reservation);
    }

    @Override
    public void confirmerReservation(Long id) throws RessourceNonTrouveeException {
        Reservation reservation = obtenirReservationParId(id);
        reservation.setStatut("CONFIRME");
        reservation.setDateModification(LocalDateTime.now());
        reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> obtenirReservationsEnAttente() {
        return reservationRepository.findByStatut("EN_ATTENTE");
    }

    @Override
    public boolean verifierDisponibiliteSalle(Long salleId, LocalDateTime debut, LocalDateTime fin) {
        List<Reservation> conflits = obtenirReservationsConflits(salleId, debut, fin);
        return conflits.isEmpty();
    }

    @Override
    public List<Reservation> obtenirHistoriqueReservationsSalle(Long salleId, LocalDateTime dateDebut, LocalDateTime dateFin) {
        return reservationRepository.findBySalleIdAndDateDebutBetween(salleId, dateDebut, dateFin);
    }
}
