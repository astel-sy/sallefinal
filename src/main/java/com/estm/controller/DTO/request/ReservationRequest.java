package com.estm.controller.DTO.request;


import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class ReservationRequest {

    @NotNull(message = "L'ID de la salle est obligatoire")
    private Long salleId;

    @NotNull(message = "L'ID du professeur est obligatoire")
    private Long professeurId;

    @NotBlank(message = "Le nom du cours est obligatoire")
    @Size(max = 200, message = "Le nom du cours ne doit pas dépasser 200 caractères")
    private String nomCours;

    @Future(message = "La date de début doit être dans le futur")
    @NotNull(message = "La date de début est obligatoire")
    private LocalDateTime dateDebut;

    @Future(message = "La date de fin doit être dans le futur")
    @NotNull(message = "La date de fin est obligatoire")
    private LocalDateTime dateFin;

    @Size(max = 1000, message = "La description ne doit pas dépasser 1000 caractères")
    private String description;

    @Size(max = 50, message = "Le type de cours ne doit pas dépasser 50 caractères")
    private String typeCours;

    @Min(value = 1, message = "Le nombre d'étudiants doit être au moins 1")
    private Integer nombreEtudiants;

    // Getters et Setters
    public Long getSalleId() { return salleId; }
    public void setSalleId(Long salleId) { this.salleId = salleId; }

    public Long getProfesseurId() { return professeurId; }
    public void setProfesseurId(Long professeurId) { this.professeurId = professeurId; }

    public String getNomCours() { return nomCours; }
    public void setNomCours(String nomCours) { this.nomCours = nomCours; }

    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }

    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTypeCours() { return typeCours; }
    public void setTypeCours(String typeCours) { this.typeCours = typeCours; }

    public Integer getNombreEtudiants() { return nombreEtudiants; }
    public void setNombreEtudiants(Integer nombreEtudiants) { this.nombreEtudiants = nombreEtudiants; }
}
