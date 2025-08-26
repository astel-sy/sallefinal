package com.estm.Entites;



import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "batiments")
public class Batiment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, unique = true, length = 100)
    private String nom;

    @Column(name = "code", nullable = false, unique = true, length = 10)
    private String code;

    @Column(name = "adresse", length = 200)
    private String adresse;

    @Column(name = "nombre_etages")
    private Integer nombreEtages;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "actif")
    private Boolean actif = true;

    @OneToMany(mappedBy = "batiment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Salle> salles = new ArrayList<>();

    // Constructeurs
    public Batiment() {}

    public Batiment(String nom, String code, String adresse, Integer nombreEtages) {
        this.nom = nom;
        this.code = code;
        this.adresse = adresse;
        this.nombreEtages = nombreEtages;
    }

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

    public List<Salle> getSalles() { return salles; }
    public void setSalles(List<Salle> salles) { this.salles = salles; }

    public void addSalle(Salle salle) {
        salles.add(salle);
        salle.setBatiment(this.nom);
    }

    public void removeSalle(Salle salle) {
        salles.remove(salle);
        salle.setBatiment(null);
    }

    public long getNombreSallesActives() {
        return salles.stream().filter(Salle::getActive).count();
    }

    @Override
    public String toString() {
        return "Batiment{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", code='" + code + '\'' +
                ", adresse='" + adresse + '\'' +
                ", nombreEtages=" + nombreEtages +
                ", actif=" + actif +
                '}';
    }
}