package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        EntityManagerFactory emf= Persistence
                .createEntityManagerFactory("GestionPU");
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        Livre sqlAvecOracle=Livre.builder()
                .codeQr("XFERA")
                .titre("Apprendre SQL avec une Base de données Oracle")
                .isbn("FE SDFDGD")
                .dateAcquisition(LocalDateTime.now())
                .datePublication(LocalDate.of(2020, 4,18))
                .build();

        System.out.println("version livre avant persist="+sqlAvecOracle.getVersion());
        em.persist(sqlAvecOracle);// creer
        em.getTransaction().commit();
        System.out.println("version livre apres persist="+sqlAvecOracle.getVersion());
        em.getTransaction().begin();
        sqlAvecOracle.setDatePublication(LocalDate.of(2020, 5,18));
        //em.merge(sqlAvecOracle);
        em.getTransaction().commit();

        System.out.println("version livre apres update="+sqlAvecOracle.getVersion());



        em.close();
        emf.close();
    }
}
