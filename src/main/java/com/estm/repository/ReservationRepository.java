package com.estm.repository;



import com.estm.Entites.Reservation;
import com.estm.repository.Repositoryper.ReservationRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long>, ReservationRepositoryCustom {

    // Trouver les réservations par salle
    List<Reservation> findBySalleId(Long salleId);

    // Trouver les réservations par professeur
    List<Reservation> findByProfesseurId(Long professeurId);

    // Trouver les réservations par statut
    List<Reservation> findByStatut(String statut);

    // Trouver les réservations entre deux dates
    List<Reservation> findByDateDebutBetween(LocalDateTime dateDebut, LocalDateTime dateFin);

    // Trouver les réservations par salle et période
    List<Reservation> findBySalleIdAndDateDebutBetween(Long salleId, LocalDateTime dateDebut, LocalDateTime dateFin);

    // Trouver les réservations par professeur et période
    List<Reservation> findByProfesseurIdAndDateDebutBetween(Long professeurId, LocalDateTime dateDebut, LocalDateTime dateFin);

    // Trouver les réservations confirmées pour une salle et une période
    @Query("SELECT r FROM Reservation r WHERE r.salle.id = :salleId AND r.statut = 'CONFIRME' " +
            "AND r.dateDebut BETWEEN :debut AND :fin ORDER BY r.dateDebut")
    List<Reservation> findReservationsConfirmeesBySalleAndPeriode(@Param("salleId") Long salleId,
                                                                  @Param("debut") LocalDateTime debut,
                                                                  @Param("fin") LocalDateTime fin);

    // Compter les réservations par salle
    long countBySalleId(Long salleId);

    // Compter les réservations par professeur
    long countByProfesseurId(Long professeurId);

    // Compter les réservations par statut
    long countByStatut(String statut);

    // Vérifier si une réservation existe pour une salle à une période donnée
    @Query("SELECT COUNT(r) > 0 FROM Reservation r WHERE r.salle.id = :salleId " +
            "AND r.statut = 'CONFIRME' AND " +
            "((r.dateDebut < :fin AND r.dateFin > :debut))")
    boolean existsReservationConflit(@Param("salleId") Long salleId,
                                     @Param("debut") LocalDateTime debut,
                                     @Param("fin") LocalDateTime fin);

    // Trouver les réservations à venir pour un professeur
    @Query("SELECT r FROM Reservation r WHERE r.professeur.id = :professeurId " +
            "AND r.dateDebut >= :maintenant AND r.statut = 'CONFIRME' ORDER BY r.dateDebut")
    List<Reservation> findReservationsFuturesByProfesseur(@Param("professeurId") Long professeurId,
                                                          @Param("maintenant") LocalDateTime maintenant);

    // Trouver les réservations passées pour une salle
    @Query("SELECT r FROM Reservation r WHERE r.salle.id = :salleId " +
            "AND r.dateFin < :maintenant ORDER BY r.dateDebut DESC")
    List<Reservation> findReservationsPasseesBySalle(@Param("salleId") Long salleId,
                                                     @Param("maintenant") LocalDateTime maintenant);
}
