package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Scanner;

public class TestNamedQuery {
    static void main() {
        try (
                EntityManagerFactory emf= Persistence.createEntityManagerFactory("GestionPU");
                EntityManager em=emf.createEntityManager();
                Scanner sc=new Scanner(System.in);){
            System.out.print("Recherche :");
            String txt=sc.nextLine().trim();
            TypedQuery<Etudiant> query=em.createNamedQuery(
                    "Etudiant.search",Etudiant.class);
            query.setParameter("txt", "%"+txt+"%");
            List<Etudiant> etudiants=query.getResultList();
            for(Etudiant e : etudiants){
                System.out.println(e.getPrenom()+", "+e.getNom());
            }


        }
    }
}
