package entites;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;


@Entity
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 81, nullable = false)
    private String nom;
    @Column(length = 123, nullable = false)
    private String prenom;

    @Column(name = "num_etudiant", length = 16, nullable = false)
    private String numeroEtudiant;

    @Column(name ="date_inscription" , nullable = false)
    private LocalDate dateInscription;

    @ManyToOne
    @JoinColumn(name = "facultes_id" )
    private Faculte faculte;

    public Etudiant() {
    }



    public Etudiant(String nom, String prenom, String numeroEtudiant, LocalDate dateInscription, Faculte faculte) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroEtudiant = numeroEtudiant;
        this.dateInscription = dateInscription;
        this.faculte = faculte;
    }

    public Faculte getFaculte() {
        return faculte;
    }

    public void setFaculte(Faculte faculte) {
        this.faculte = faculte;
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

    public String getNumeroEtudiant() {
        return numeroEtudiant;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNumeroEtudiant(String numeroEtudiant) {
        this.numeroEtudiant = numeroEtudiant;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(getId(), etudiant.getId()) && Objects.equals(getNom(), etudiant.getNom()) && Objects.equals(getPrenom(), etudiant.getPrenom()) && Objects.equals(getNumeroEtudiant(), etudiant.getNumeroEtudiant()) && Objects.equals(getDateInscription(), etudiant.getDateInscription());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNom(), getPrenom(), getNumeroEtudiant(), getDateInscription());
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", numeroEtudiant='" + numeroEtudiant + '\'' +
                ", dateInscription=" + dateInscription +
                '}';
    }
}
