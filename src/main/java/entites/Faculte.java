package entites;


import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "facultes")
public class Faculte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 255, nullable = false)
    private String nom;


    @Column(length = 20, nullable = false)
    private String batiment;


    private int nbEtudiants;

    @ManyToOne
    @JoinColumn(name = "universites_id")
    private Universite universite;

    public Faculte() {
    }


    public Faculte(String nom, String batiment) {
        this.nom = nom;
        this.batiment = batiment;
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

    public String getBatiment() {
        return batiment;
    }

    public int getNbEtudiants() {
        return nbEtudiants;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setBatiment(String batiment) {
        this.batiment = batiment;
    }

    public void setNbEtudiants(EntityManagerFactory emf) {

        try (EntityManager em = emf.createEntityManager()) {
            // Requête optimisée qui filtre directement en base
            List<Etudiant> etudiants = em.createQuery(
                            "SELECT e FROM Etudiant e WHERE e.faculte.id = :faculteId",
                            Etudiant.class)
                    .setParameter("faculteId", this.getId())
                    .getResultList();

            this.nbEtudiants = etudiants.size();

            if (etudiants.isEmpty()) {
                System.out.println("La faculté ne contient pas d'étudiants");
            } else {
                System.out.println("La faculté contient " + this.nbEtudiants + " étudiant(s)");
            }



            // Cette solution n'est pas bonne, elle appel toute la table pour ensuite la trier (pas performant)
          /*  etudiants = etudiants.stream().filter(etudiant -> etudiant.getFaculte().getId() == this.getId()).toList();
            this.nbEtudiants = etudiants.size();*/

        }
    }

    @Override
    public String toString() {
        return "Faculte{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", batiment='" + batiment + '\'' +
                ", nbEtudiants=" + nbEtudiants +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Faculte faculte = (Faculte) o;
        return getNbEtudiants() == faculte.getNbEtudiants() && Objects.equals(getId(), faculte.getId()) && Objects.equals(getNom(), faculte.getNom()) && Objects.equals(getBatiment(), faculte.getBatiment());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNom(), getBatiment(), getNbEtudiants());
    }
}
