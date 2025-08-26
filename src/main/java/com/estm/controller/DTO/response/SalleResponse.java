package com.estm.controller.DTO.response;



import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de réponse pour les salles de classe
 * Contient les informations détaillées d'une salle à exposer via l'API
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Détails d'une salle de classe")
public class SalleResponse {

    @Schema(description = "ID unique de la salle", example = "1")
    private Long id;

    @Schema(description = "Nom de la salle", example = "Amphithéâtre A101")
    private String nom;

    @Schema(description = "Capacité d'accueil de la salle", example = "200")
    private Integer capacite;

    @Schema(description = "Indique si la salle est équipée d'un projecteur", example = "true")
    private Boolean projecteur;

    @Schema(description = "Indique si la salle dispose d'ordinateurs", example = "true")
    private Boolean ordinateurs;

    @Schema(description = "Nom du bâtiment où se trouve la salle", example = "Bâtiment Principal")
    private String batiment;

    @Schema(description = "Étage où se trouve la salle", example = "1")
    private Integer etage;

    @Schema(description = "Indique si la salle est active", example = "true")
    private Boolean active;

    @Schema(description = "Statut de disponibilité de la salle", example = "DISPONIBLE")
    private String statutDisponibilite;

    @Schema(description = "Prochain créneau disponible")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime prochainCreneauDisponible;

    @Schema(description = "Nombre total de réservations pour cette salle", example = "15")
    private Integer nombreReservations;

    @Schema(description = "Taux d'occupation de la salle (en pourcentage)", example = "75.5")
    private Double tauxOccupation;

    @Schema(description = "Équipements supplémentaires de la salle")
    private List<String> equipements;

    @Schema(description = "Date de création de la salle")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dateCreation;

    @Schema(description = "Date de dernière modification de la salle")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dateModification;

    // Constructeurs
    public SalleResponse() {
        // Constructeur par défaut
    }

    public SalleResponse(Long id, String nom, Integer capacite, Boolean projecteur,
                         Boolean ordinateurs, String batiment, Integer etage,
                         Boolean active) {
        this.id = id;
        this.nom = nom;
        this.capacite = capacite;
        this.projecteur = projecteur;
        this.ordinateurs = ordinateurs;
        this.batiment = batiment;
        this.etage = etage;
        this.active = active;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Integer getCapacite() {
        return capacite;
    }

    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }

    public Boolean getProjecteur() {
        return projecteur;
    }

    public void setProjecteur(Boolean projecteur) {
        this.projecteur = projecteur;
    }

    public Boolean getOrdinateurs() {
        return ordinateurs;
    }

    public void setOrdinateurs(Boolean ordinateurs) {
        this.ordinateurs = ordinateurs;
    }

    public String getBatiment() {
        return batiment;
    }

    public void setBatiment(String batiment) {
        this.batiment = batiment;
    }

    public Integer getEtage() {
        return etage;
    }

    public void setEtage(Integer etage) {
        this.etage = etage;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getStatutDisponibilite() {
        return statutDisponibilite;
    }

    public void setStatutDisponibilite(String statutDisponibilite) {
        this.statutDisponibilite = statutDisponibilite;
    }

    public LocalDateTime getProchainCreneauDisponible() {
        return prochainCreneauDisponible;
    }

    public void setProchainCreneauDisponible(LocalDateTime prochainCreneauDisponible) {
        this.prochainCreneauDisponible = prochainCreneauDisponible;
    }

    public Integer getNombreReservations() {
        return nombreReservations;
    }

    public void setNombreReservations(Integer nombreReservations) {
        this.nombreReservations = nombreReservations;
    }

    public Double getTauxOccupation() {
        return tauxOccupation;
    }

    public void setTauxOccupation(Double tauxOccupation) {
        this.tauxOccupation = tauxOccupation;
    }

    public List<String> getEquipements() {
        return equipements;
    }

    public void setEquipements(List<String> equipements) {
        this.equipements = equipements;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    // Méthodes utilitaires
    @JsonProperty("nomComplet")
    @Schema(description = "Nom complet de la salle avec bâtiment et étage", example = "Amphithéâtre A101 - Bâtiment Principal (Étage 1)")
    public String getNomComplet() {
        return String.format("%s - %s (Étage %d)", nom, batiment, etage);
    }

    @JsonProperty("equipementsListe")
    @Schema(description = "Liste des équipements formatée")
    public String getEquipementsListe() {
        if (equipements == null || equipements.isEmpty()) {
            return "Aucun équipement spécifique";
        }
        return String.join(", ", equipements);
    }

    @JsonProperty("estEquipee")
    @Schema(description = "Indique si la salle est équipée", example = "true")
    public Boolean getEstEquipee() {
        return Boolean.TRUE.equals(projecteur) || Boolean.TRUE.equals(ordinateurs) ||
                (equipements != null && !equipements.isEmpty());
    }

    // Pattern Builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String nom;
        private Integer capacite;
        private Boolean projecteur;
        private Boolean ordinateurs;
        private String batiment;
        private Integer etage;
        private Boolean active;
        private String statutDisponibilite;
        private LocalDateTime prochainCreneauDisponible;
        private Integer nombreReservations;
        private Double tauxOccupation;
        private List<String> equipements;
        private LocalDateTime dateCreation;
        private LocalDateTime dateModification;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder nom(String nom) {
            this.nom = nom;
            return this;
        }

        public Builder capacite(Integer capacite) {
            this.capacite = capacite;
            return this;
        }

        public Builder projecteur(Boolean projecteur) {
            this.projecteur = projecteur;
            return this;
        }

        public Builder ordinateurs(Boolean ordinateurs) {
            this.ordinateurs = ordinateurs;
            return this;
        }

        public Builder batiment(String batiment) {
            this.batiment = batiment;
            return this;
        }

        public Builder etage(Integer etage) {
            this.etage = etage;
            return this;
        }

        public Builder active(Boolean active) {
            this.active = active;
            return this;
        }

        public Builder statutDisponibilite(String statutDisponibilite) {
            this.statutDisponibilite = statutDisponibilite;
            return this;
        }

        public Builder prochainCreneauDisponible(LocalDateTime prochainCreneauDisponible) {
            this.prochainCreneauDisponible = prochainCreneauDisponible;
            return this;
        }

        public Builder nombreReservations(Integer nombreReservations) {
            this.nombreReservations = nombreReservations;
            return this;
        }

        public Builder tauxOccupation(Double tauxOccupation) {
            this.tauxOccupation = tauxOccupation;
            return this;
        }

        public Builder equipements(List<String> equipements) {
            this.equipements = equipements;
            return this;
        }

        public Builder dateCreation(LocalDateTime dateCreation) {
            this.dateCreation = dateCreation;
            return this;
        }

        public Builder dateModification(LocalDateTime dateModification) {
            this.dateModification = dateModification;
            return this;
        }

        public SalleResponse build() {
            SalleResponse response = new SalleResponse();
            response.setId(id);
            response.setNom(nom);
            response.setCapacite(capacite);
            response.setProjecteur(projecteur);
            response.setOrdinateurs(ordinateurs);
            response.setBatiment(batiment);
            response.setEtage(etage);
            response.setActive(active);
            response.setStatutDisponibilite(statutDisponibilite);
            response.setProchainCreneauDisponible(prochainCreneauDisponible);
            response.setNombreReservations(nombreReservations);
            response.setTauxOccupation(tauxOccupation);
            response.setEquipements(equipements);
            response.setDateCreation(dateCreation);
            response.setDateModification(dateModification);
            return response;
        }
    }

    // Méthodes de création rapide
    public static SalleResponse createBasic(Long id, String nom, Integer capacite, String batiment, Integer etage) {
        return new SalleResponse(id, nom, capacite, false, false, batiment, etage, true);
    }

    public static SalleResponse createWithEquipment(Long id, String nom, Integer capacite,
                                                    Boolean projecteur, Boolean ordinateurs,
                                                    String batiment, Integer etage) {
        SalleResponse response = new SalleResponse(id, nom, capacite, projecteur, ordinateurs, batiment, etage, true);
        return response;
    }

    // Override des méthodes standard
    @Override
    public String toString() {
        return "SalleResponse{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", capacite=" + capacite +
                ", projecteur=" + projecteur +
                ", ordinateurs=" + ordinateurs +
                ", batiment='" + batiment + '\'' +
                ", etage=" + etage +
                ", active=" + active +
                ", statutDisponibilite='" + statutDisponibilite + '\'' +
                ", nombreReservations=" + nombreReservations +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SalleResponse that = (SalleResponse) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}