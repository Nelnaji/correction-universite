package entites;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "universites")
public class Universite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(length = 255, nullable = false)
    private String nom;

    @Column(length = 180, nullable = false )
    private String ville;

    @Column(name = "date_fondation")
    private LocalDate dateFondation;


    public Universite() {
    }

    public Universite(String nom, String ville, LocalDate dateFondation) {
        this.nom = nom;
        this.ville = ville;
        this.dateFondation = dateFondation;
    }


    public Integer getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public LocalDate getDateFondation() {
        return dateFondation;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setDateFondation(LocalDate dateFondation) {
        this.dateFondation = dateFondation;
    }

    @Override
    public String toString() {
        return "Universite{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", ville='" + ville + '\'' +
                ", dateFondation=" + dateFondation +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Universite that = (Universite) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getNom(), that.getNom()) && Objects.equals(getVille(), that.getVille()) && Objects.equals(getDateFondation(), that.getDateFondation());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNom(), getVille(), getDateFondation());
    }
}
