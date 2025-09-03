import entites.Etudiant;
import entites.Faculte;
import entites.Universite;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class GestionUniversite {


    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exercice-universite");


        Universite ulb = new Universite("ULB", "Bruxelles", LocalDate.now());
        Universite ucl = new Universite("UCL" , "Louvain-la-neuve", LocalDate.now());

        Faculte sciencepo = new Faculte("Science Politique", "14b");
        sciencepo.setUniversite(ulb);

        Faculte arts = new Faculte("Facultés des arts", "7a");

        arts.setUniversite(ucl);


        Etudiant e1 = new Etudiant("test", "testatat", "445dfd" , LocalDate.now(), sciencepo);
        Etudiant e2 = new Etudiant("test", "testatat", "445" , LocalDate.now(), sciencepo);
        Etudiant e3 = new Etudiant("test", "testatat", "445fd" , LocalDate.now(), sciencepo);
        Etudiant e4 = new Etudiant("test", "testatat", "445dd" , LocalDate.now(), sciencepo);
        Etudiant e5 = new Etudiant("test", "testatat", "445fd" , LocalDate.now(), sciencepo);
        Etudiant e6 = new Etudiant("test", "testatat", "445fd" , LocalDate.now(), sciencepo);
        Etudiant e7 = new Etudiant("test", "testatat", "445fd" , LocalDate.now(), arts);
        Etudiant e8 = new Etudiant("test", "testatat", "445fd" , LocalDate.now(), arts);
        Etudiant e9 = new Etudiant("test", "testatat", "445fd" , LocalDate.now(), arts);





        try{
            EntityManager em = emf.createEntityManager();

            em.getTransaction().begin(); // ceci est un panier

            em.persist(ulb);
            em.persist(ucl);

            em.persist(sciencepo);
            em.persist(arts);


            em.persist(e1);
            em.persist(e2);
            em.persist(e3);
            em.persist(e4);
            em.persist(e5);
            em.persist(e6);
            em.persist(e7);
            em.persist(e8);
            em.persist(e9);
            em.getTransaction().commit();


        } catch( Exception e ){

            System.out.println(e.getMessage());
        }


        sciencepo.setNbEtudiants(emf);
        System.out.println(sciencepo.getNbEtudiants());




    }
}
