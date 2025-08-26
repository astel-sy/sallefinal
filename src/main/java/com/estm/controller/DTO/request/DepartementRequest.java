package com.estm.controller.DTO.request;


import jakarta.validation.constraints.*;

public class DepartementRequest {

    @NotBlank(message = "Le nom du département est obligatoire")
    @Size(max = 100, message = "Le nom du département ne doit pas dépasser 100 caractères")
    private String nom;

    @NotBlank(message = "Le code du département est obligatoire")
    @Size(max = 10, message = "Le code du département ne doit pas dépasser 10 caractères")
    private String code;

    @Size(max = 1000, message = "La description ne doit pas dépasser 1000 caractères")
    private String description;

    @Size(max = 50, message = "Le bâtiment ne doit pas dépasser 50 caractères")
    private String batiment;

    private Boolean actif = true;

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getBatiment() { return batiment; }
    public void setBatiment(String batiment) { this.batiment = batiment; }

    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }
}