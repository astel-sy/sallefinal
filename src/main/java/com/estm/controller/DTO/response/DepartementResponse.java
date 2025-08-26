package com.estm.controller.DTO.response;



public class DepartementResponse {

    private Long id;
    private String nom;
    private String code;
    private String description;
    private String batiment;
    private Boolean actif;
    private Integer nombreProfesseurs;

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public Integer getNombreProfesseurs() { return nombreProfesseurs; }
    public void setNombreProfesseurs(Integer nombreProfesseurs) { this.nombreProfesseurs = nombreProfesseurs; }
}
