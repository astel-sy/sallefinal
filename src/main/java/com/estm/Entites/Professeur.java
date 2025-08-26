package com.estm.Entites;



import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "professeurs")
public class Professeur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "prenom", nullable = false, length = 100)
    private String prenom;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "departement", length = 100)
    private String departement;

    @Column(name = "telephone", length = 20)
    private String telephone;

    @Column(name = "actif")
    private Boolean actif = true;

    @OneToMany(mappedBy = "professeur", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Departement> reservations = new ArrayList<>();

    // Constructeurs
    public Professeur() {}

    public Professeur(String nom, String prenom, String email, String departement, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.departement = departement;
        this.telephone = telephone;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }

    public List<Departement> getReservations() { return reservations; }
    public void setReservations(List<Departement> reservations) { this.reservations = reservations; }

   /*** public void addReservation(Departement reservation) {
        reservations.add(reservation);
        reservation.setProfesseur(this);
    }

    public void removeReservation(Departement reservation) {
        reservations.remove(reservation);
        reservation.setProfesseur(null);
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }***/

    @Override
    public String toString() {
        return "Professeur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", departement='" + departement + '\'' +
                ", telephone='" + telephone + '\'' +
                ", actif=" + actif +
                '}';
    }
}