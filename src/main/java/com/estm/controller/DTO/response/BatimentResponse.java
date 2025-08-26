package com.estm.controller.DTO.response;



public class BatimentResponse {

    private Long id;
    private String nom;
    private String code;
    private String adresse;
    private Integer nombreEtages;
    private String description;
    private Boolean actif;
    private Integer nombreSalles;
    private Integer nombreSallesActives;

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public Integer getNombreSalles() { return nombreSalles; }
    public void setNombreSalles(Integer nombreSalles) { this.nombreSalles = nombreSalles; }

    public Integer getNombreSallesActives() { return nombreSallesActives; }
    public void setNombreSallesActives(Integer nombreSallesActives) { this.nombreSallesActives = nombreSallesActives; }
}