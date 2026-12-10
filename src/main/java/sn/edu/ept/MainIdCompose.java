package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainIdCompose {
    static void main() {
        try(
                EntityManagerFactory emf= Persistence.createEntityManagerFactory("GestionPU");
        EntityManager em=emf.createEntityManager();) {
            em.getTransaction().begin();
            RegionId id=new RegionId();
            id.setCode("TH");
            id.setCodePays("SN");

            Region th=new Region();
            th.setId(id);
            th.setNom("Thiès");
            em.persist(th);


            RegionId id2=new RegionId();
            id2.setCode("TH");
            id2.setCodePays("SN");

            Region tmp=em.find(Region.class,id2);
            System.out.println("region tmp="+tmp.getNom());

            em.getTransaction().commit();
        }

    }
}
