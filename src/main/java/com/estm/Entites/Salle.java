package com.estm.Entites;

import com.estm.Entites.Reservation;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, unique = true, length = 50)
    private String nom;

    @Column(name = "capacite", nullable = false)
    private Integer capacite;

    @Column(name = "projecteur")
    private Boolean projecteur = false;

    @Column(name = "ordinateurs")
    private Boolean ordinateurs = false;

    @Column(name = "batiment", length = 50)
    private String batiment;

    @Column(name = "etage")
    private Integer etage;

    @Column(name = "active")
    private Boolean active = true;

    @OneToMany(mappedBy = "salle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Departement> reservations = new ArrayList<>();

    // Constructeurs
    public Salle() {}

    public Salle(String nom, Integer capacite, Boolean projecteur, Boolean ordinateurs, String batiment, Integer etage) {
        this.nom = nom;
        this.capacite = capacite;
        this.projecteur = projecteur;
        this.ordinateurs = ordinateurs;
        this.batiment = batiment;
        this.etage = etage;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    /***public List<Departement> getReservations() { return reservations; }
    public void setReservations(List<Departement> reservations) { this.reservations = reservations; }

    public void addReservation(Departement reservation) {
        reservations.add(reservation);
        reservation.setSalle(this);
    }

    public void removeReservation(Departement reservation) {
        reservations.remove(reservation);
        reservation.setSalle(null);
    }***/

    @Override
    public String toString() {
        return "Salle{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", capacite=" + capacite +
                ", projecteur=" + projecteur +
                ", ordinateurs=" + ordinateurs +
                ", batiment='" + batiment + '\'' +
                ", etage=" + etage +
                ", active=" + active +
                '}';
    }
}