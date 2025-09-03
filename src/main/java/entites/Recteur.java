package entites;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "recteurs")
public class Recteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 81, nullable = false)
    private String nom;

    @Column(length = 123, nullable = false)
    private String prenom;
    @Column(name = "date_nomination", nullable = false)
    private LocalDate dateNomination;


    @OneToOne
    @JoinColumn(name = "universites_id")
    private Universite universite;

    public Recteur() {
    }

    public Recteur(String nom, String prenom, LocalDate dateNomination, Universite universite) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNomination = dateNomination;
        this.universite = universite;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setDateNomination(LocalDate dateNomination) {
        this.dateNomination = dateNomination;
    }

    public void setUniversite(Universite universite) {
        this.universite = universite;
    }

    public Universite getUniversite() {
        return universite;
    }

    public Integer getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public LocalDate getDateNomination() {
        return dateNomination;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Recteur recteur = (Recteur) o;
        return Objects.equals(getId(), recteur.getId()) && Objects.equals(getNom(), recteur.getNom()) && Objects.equals(getPrenom(), recteur.getPrenom()) && Objects.equals(getDateNomination(), recteur.getDateNomination());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNom(), getPrenom(), getDateNomination());
    }

    @Override
    public String toString() {
        return "Recteur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNomination=" + dateNomination +
                '}';
    }
}
