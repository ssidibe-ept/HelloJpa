package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainHeritage {
    static void main() {
        EntityManagerFactory emf= Persistence
                .createEntityManagerFactory("GestionPU");
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();

        var ens=new Enseignant();
        ens.setPrenom("Aminata");
        ens.setNom("Diagne");
        ens.setMatiere("Java");
        var ensContact=new Contact();
        ensContact.setEmail("adiagne@ept.edu.sn");
        ens.setContact(ensContact);

        em.persist(ens);

        Etudiant e=new Etudiant();
        e.setDepartement("GIT");
        e.setNiveau(4);
        e.setFiliere("GIT");
        e.setPrenom("Abdou");
        e.setNom("Fall");
        var eContact=new Contact();
        eContact.setEmail("afall@ept.edu.sn");
        e.setContact(eContact);
        em.persist(e);

        var p=new Personne();
        p.setPrenom("Fallou");
        p.setNom("Ndiaye");
        var pContact=new Contact();
        pContact.setEmail("fndiaye@ept.edu.sn");
        p.setContact(pContact);
        em.persist(p);

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}
