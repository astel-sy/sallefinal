package com.estm.Entites;



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salle_id", nullable = false)
    private Salle salle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professeur_id", nullable = false)
    private Professeur professeur;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDateTime dateFin;

    @Column(name = "nom_cours", nullable = false, length = 200)
    private String nomCours;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "type_cours", length = 50)
    private String typeCours; // CM, TD, TP, Réunion, etc.

    @Column(name = "nombre_etudiants")
    private Integer nombreEtudiants;

    @Column(name = "statut", length = 20)
    private String statut = "CONFIRME"; // CONFIRME, ANNULE, EN_ATTENTE

    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();

    @Column(name = "date_modification")
    private LocalDateTime dateModification;

    // Constructeurs
    public Reservation() {}

    public Reservation(Salle salle, Professeur professeur, LocalDateTime dateDebut,
                       LocalDateTime dateFin, String nomCours) {
        this.salle = salle;
        this.professeur = professeur;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nomCours = nomCours;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Salle getSalle() { return salle; }
    public void setSalle(Salle salle) { this.salle = salle; }

    public Professeur getProfesseur() { return professeur; }
    public void setProfesseur(Professeur professeur) { this.professeur = professeur; }

    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }

    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }

    public String getNomCours() { return nomCours; }
    public void setNomCours(String nomCours) { this.nomCours = nomCours; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTypeCours() { return typeCours; }
    public void setTypeCours(String typeCours) { this.typeCours = typeCours; }

    public Integer getNombreEtudiants() { return nombreEtudiants; }
    public void setNombreEtudiants(Integer nombreEtudiants) { this.nombreEtudiants = nombreEtudiants; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public LocalDateTime getDateModification() { return dateModification; }
    public void setDateModification(LocalDateTime dateModification) { this.dateModification = dateModification; }

    @PreUpdate
    public void preUpdate() {
        this.dateModification = LocalDateTime.now();
    }

    public boolean estEnConflit(LocalDateTime debut, LocalDateTime fin) {
        return (this.dateDebut.isBefore(fin) && this.dateFin.isAfter(debut));
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", salle=" + (salle != null ? salle.getNom() : "null") +
                ", professeur=" + (professeur != null ? professeur.getNom() : "null") +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", nomCours='" + nomCours + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }
}