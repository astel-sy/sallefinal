package com.estm.controller.DTO.response;




public class ProfesseurResponse {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String departement;
    private String telephone;
    private Boolean actif;
    private String nomComplet;
    private Integer nombreReservations;

    // Constructeurs
    public ProfesseurResponse() {}

    public ProfesseurResponse(Long id, String nom, String prenom, String email,
                              String departement, String telephone, Boolean actif,
                              String nomComplet, Integer nombreReservations) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.departement = departement;
        this.telephone = telephone;
        this.actif = actif;
        this.nomComplet = nomComplet;
        this.nombreReservations = nombreReservations;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public Integer getNombreReservations() {
        return nombreReservations;
    }

    public void setNombreReservations(Integer nombreReservations) {
        this.nombreReservations = nombreReservations;
    }

    // Méthodes utilitaires
    @Override
    public String toString() {
        return "ProfesseurResponse{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", departement='" + departement + '\'' +
                ", telephone='" + telephone + '\'' +
                ", actif=" + actif +
                ", nomComplet='" + nomComplet + '\'' +
                ", nombreReservations=" + nombreReservations +
                '}';
    }

    // Pattern Builder optionnel
    public static class Builder {
        private Long id;
        private String nom;
        private String prenom;
        private String email;
        private String departement;
        private String telephone;
        private Boolean actif;
        private String nomComplet;
        private Integer nombreReservations;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder nom(String nom) {
            this.nom = nom;
            return this;
        }

        public Builder prenom(String prenom) {
            this.prenom = prenom;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder departement(String departement) {
            this.departement = departement;
            return this;
        }

        public Builder telephone(String telephone) {
            this.telephone = telephone;
            return this;
        }

        public Builder actif(Boolean actif) {
            this.actif = actif;
            return this;
        }

        public Builder nomComplet(String nomComplet) {
            this.nomComplet = nomComplet;
            return this;
        }

        public Builder nombreReservations(Integer nombreReservations) {
            this.nombreReservations = nombreReservations;
            return this;
        }

        public ProfesseurResponse build() {
            return new ProfesseurResponse(id, nom, prenom, email, departement,
                    telephone, actif, nomComplet, nombreReservations);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}