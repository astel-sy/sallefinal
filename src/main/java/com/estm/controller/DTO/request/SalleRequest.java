package com.estm.controller.DTO.request;


import jakarta.validation.constraints.*;

public class SalleRequest {

    @NotBlank(message = "Le nom de la salle est obligatoire")
    @Size(max = 50, message = "Le nom de la salle ne doit pas dépasser 50 caractères")
    private String nom;

    @NotNull(message = "La capacité est obligatoire")
    @Min(value = 1, message = "La capacité doit être au moins 1")
    private Integer capacite;

    private Boolean projecteur = false;

    private Boolean ordinateurs = false;

    @Size(max = 50, message = "Le bâtiment ne doit pas dépasser 50 caractères")
    private String batiment;

    @Min(value = 0, message = "L'étage ne peut pas être négatif")
    private Integer etage;

    private Boolean active = true;

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Integer getCapacite() { return capacite; }
    public void setCapacite(Integer capacite) { this.capacite = capacite; }

    public Boolean getProjecteur() { return projecteur; }
    public void setProjecteur(Boolean projecteur) { this.projecteur = projecteur; }

    public Boolean getOrdinateurs() { return ordinateurs; }
    public void setOrdinateurs(Boolean ordinateurs) { this.ordinateurs = ordinateurs; }

    public String getBatiment() { return batiment; }
    public void setBatiment(String batiment) { this.batiment = batiment; }

    public Integer getEtage() { return etage; }
    public void setEtage(Integer etage) { this.etage = etage; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
