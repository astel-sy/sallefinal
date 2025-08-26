package com.estm.Entites;




import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departements")
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, unique = true, length = 100)
    private String nom;

    @Column(name = "code", nullable = false, unique = true, length = 10)
    private String code;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "batiment", length = 50)
    private String batiment;

    @Column(name = "actif")
    private Boolean actif = true;

    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Professeur> professeurs = new ArrayList<>();

    // Constructeurs
    public Departement() {}

    public Departement(String nom, String code, String batiment) {
        this.nom = nom;
        this.code = code;
        this.batiment = batiment;
    }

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

    public List<Professeur> getProfesseurs() { return professeurs; }
    public void setProfesseurs(List<Professeur> professeurs) { this.professeurs = professeurs; }

    public void addProfesseur(Professeur professeur) {
        professeurs.add(professeur);
        professeur.setDepartement(this.nom);
    }

    public void removeProfesseur(Professeur professeur) {
        professeurs.remove(professeur);
        professeur.setDepartement(null);
    }

    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", code='" + code + '\'' +
                ", batiment='" + batiment + '\'' +
                ", actif=" + actif +
                '}';
    }
}