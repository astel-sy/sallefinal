package com.estm.controller.DTO.request;

import jakarta.validation.constraints.*;

public class BatimentRequest {

    @NotBlank(message = "Le nom du bâtiment est obligatoire")
    @Size(max = 100, message = "Le nom du bâtiment ne doit pas dépasser 100 caractères")
    private String nom;

    @NotBlank(message = "Le code du bâtiment est obligatoire")
    @Size(max = 10, message = "Le code du bâtiment ne doit pas dépasser 10 caractères")
    private String code;

    @Size(max = 200, message = "L'adresse ne doit pas dépasser 200 caractères")
    private String adresse;

    @Min(value = 1, message = "Le nombre d'étages doit être au moins 1")
    private Integer nombreEtages;

    @Size(max = 1000, message = "La description ne doit pas dépasser 1000 caractères")
    private String description;

    private Boolean actif = true;

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public Integer getNombreEtages() { return nombreEtages; }
    public void setNombreEtages(Integer nombreEtages) { this.nombreEtages = nombreEtages; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }
}
