package sn.edu.ept;

import jakarta.persistence.*;

import java.util.List;
import java.util.Scanner;

public class TestRequete {
    static void main() {
        try (
                EntityManagerFactory emf= Persistence.createEntityManagerFactory("GestionPU");
                EntityManager em=emf.createEntityManager();
                Scanner sc=new Scanner(System.in);){
            System.out.print("Recherche :");
            String txt=sc.nextLine().trim();
            String jpql="select e from Etudiant e where" +
                    " e.prenom like :txt or" +
                    " e.nom like :txt";
            TypedQuery<Etudiant> query=em.createQuery(jpql, Etudiant.class);
            query.setParameter("txt", "%"+txt+"%");
            //Query query=em.createQuery(jpql);
            List<Etudiant> etudiants=query.getResultList();
            for(Etudiant e : etudiants){
                System.out.println(e.getPrenom()+", "+e.getNom());
            }


        }
    }
}
