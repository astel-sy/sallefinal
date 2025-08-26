package com.estm.repository.Repositoryper;


import com.estm.Entites.Reservation;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepositoryCustom {

    // Trouver les réservations en conflit pour une salle et une période
    List<Reservation> findConflictingReservations(Long salleId, LocalDateTime debut, LocalDateTime fin);

    // Trouver les réservations par professeur avec une période étendue
    List<Reservation> findReservationsByProfesseurAndPeriode(Long professeurId, LocalDateTime debut, LocalDateTime fin);

    // Trouver les réservations groupées par salle et jour
    List<Object[]> findReservationsGroupedBySalleAndDay(LocalDateTime debut, LocalDateTime fin);

    // Trouver les créneaux disponibles pour une salle sur une période
    List<LocalDateTime[]> findCreneauxDisponibles(Long salleId, LocalDateTime debutPeriode, LocalDateTime finPeriode);

    // Statistiques d'utilisation des salles
    List<Object[]> getStatistiquesUtilisationSalles(LocalDateTime dateDebut, LocalDateTime dateFin);

    // Réservations récurrentes (pattern complexe)
    List<Reservation> findReservationsRecurrentes(Long salleId, String patternRecurrence);
}
