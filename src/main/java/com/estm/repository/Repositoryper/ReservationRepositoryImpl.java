package com.estm.repository.Repositoryper;



import com.estm.Entites.Reservation;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ReservationRepositoryImpl implements ReservationRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Reservation> findConflictingReservations(Long salleId, LocalDateTime debut, LocalDateTime fin) {
        String jpql = "SELECT r FROM Reservation r WHERE r.salle.id = :salleId " +
                "AND r.statut = 'CONFIRME' AND " +
                "((r.dateDebut < :fin AND r.dateFin > :debut)) " +
                "ORDER BY r.dateDebut";

        return entityManager.createQuery(jpql, Reservation.class)
                .setParameter("salleId", salleId)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .getResultList();
    }

    @Override
    public List<Reservation> findReservationsByProfesseurAndPeriode(Long professeurId, LocalDateTime debut, LocalDateTime fin) {
        String jpql = "SELECT r FROM Reservation r WHERE r.professeur.id = :professeurId " +
                "AND ((r.dateDebut BETWEEN :debut AND :fin) OR " +
                "(r.dateFin BETWEEN :debut AND :fin) OR " +
                "(r.dateDebut <= :debut AND r.dateFin >= :fin)) " +
                "ORDER BY r.dateDebut";

        return entityManager.createQuery(jpql, Reservation.class)
                .setParameter("professeurId", professeurId)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .getResultList();
    }

    @Override
    public List<Object[]> findReservationsGroupedBySalleAndDay(LocalDateTime debut, LocalDateTime fin) {
        String jpql = "SELECT r.salle.id, FUNCTION('DATE', r.dateDebut), COUNT(r) " +
                "FROM Reservation r WHERE r.dateDebut BETWEEN :debut AND :fin " +
                "AND r.statut = 'CONFIRME' " +
                "GROUP BY r.salle.id, FUNCTION('DATE', r.dateDebut) " +
                "ORDER BY r.salle.id, FUNCTION('DATE', r.dateDebut)";

        return entityManager.createQuery(jpql, Object[].class)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .getResultList();
    }

    @Override
    public List<LocalDateTime[]> findCreneauxDisponibles(Long salleId, LocalDateTime debutPeriode, LocalDateTime finPeriode) {
        // Implémentation complexe pour trouver les créneaux disponibles
        // entre les réservations existantes
        String jpql = "SELECT r.dateFin, next_r.dateDebut FROM Reservation r " +
                "LEFT JOIN Reservation next_r ON r.salle.id = next_r.salle.id " +
                "AND next_r.dateDebut = (SELECT MIN(r2.dateDebut) FROM Reservation r2 " +
                "WHERE r2.salle.id = r.salle.id AND r2.dateDebut > r.dateFin) " +
                "WHERE r.salle.id = :salleId AND r.dateFin BETWEEN :debut AND :fin " +
                "AND next_r.dateDebut IS NOT NULL " +
                "AND TIMEDIFF(next_r.dateDebut, r.dateFin) >= '00:30:00'"; // Créneaux d'au moins 30 minutes

        return entityManager.createQuery(jpql, LocalDateTime[].class)
                .setParameter("salleId", salleId)
                .setParameter("debut", debutPeriode)
                .setParameter("fin", finPeriode)
                .getResultList();
    }

    @Override
    public List<Object[]> getStatistiquesUtilisationSalles(LocalDateTime dateDebut, LocalDateTime dateFin) {
        String jpql = "SELECT s.id, s.nom, COUNT(r), " +
                "SUM(TIMESTAMPDIFF(MINUTE, r.dateDebut, r.dateFin)) " +
                "FROM Salle s LEFT JOIN Reservation r ON s.id = r.salle.id " +
                "AND r.dateDebut BETWEEN :dateDebut AND :dateFin " +
                "AND r.statut = 'CONFIRME' " +
                "WHERE s.active = true " +
                "GROUP BY s.id, s.nom " +
                "ORDER BY COUNT(r) DESC";

        return entityManager.createQuery(jpql, Object[].class)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .getResultList();
    }

    @Override
    public List<Reservation> findReservationsRecurrentes(Long salleId, String patternRecurrence) {
        // Implémentation pour les réservations récurrentes
        // (pattern complexe dépendant de la stratégie de récurrence)
        String jpql = "SELECT r FROM Reservation r WHERE r.salle.id = :salleId " +
                "AND r.patternRecurrence = :pattern " +
                "ORDER BY r.dateDebut";

        return entityManager.createQuery(jpql, Reservation.class)
                .setParameter("salleId", salleId)
                .setParameter("pattern", patternRecurrence)
                .getResultList();
    }
}
