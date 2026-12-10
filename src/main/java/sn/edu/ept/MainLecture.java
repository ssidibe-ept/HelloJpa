package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainLecture {
    static void main() {
        EntityManagerFactory emf= Persistence
                .createEntityManagerFactory("GestionPU");
        EntityManager em=emf.createEntityManager();

        Etudiant p=em.find(Etudiant.class, 2);
        System.out.println("prenom="+p.getPrenom());
        System.out.println("dept="+p.getDepartement());

        em.close();
        emf.close();
    }
}
