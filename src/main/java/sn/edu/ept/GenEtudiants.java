package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Random;
import java.util.Scanner;

public class GenEtudiants {

    private static final double tauxFille=0.45;
    private static final double tauxEtrangers=0.04;


    static void main() {
        try (
                EntityManagerFactory emf= Persistence.createEntityManagerFactory("GestionPU");
                EntityManager em=emf.createEntityManager();
                Scanner sc=new Scanner(System.in);){
            System.out.print("Entrer le nbe etudiants a creer :");
            Integer nbE=sc.nextInt();
            System.out.println("Génération de "+nbE+" etudiant(s)");
            em.getTransaction().begin();
            for (int i = 1; i <= nbE; i++) {
                Etudiant e=generateEtudiant(i);
                em.persist(e);
            }
            em.getTransaction().commit();

        }

    }

    private static Etudiant generateEtudiant(int num) {
        Genre genre;
        boolean isSN=true;
        String prenom;
        String nom;
        String [] prenomsData;
        if(Math.random()<tauxFille){
            genre=Genre.FEMININ;
            if(Math.random()< tauxEtrangers){
                System.out.println("gen etrangere");
                isSN=false;
                prenom=randomValue(DataUtils.PRENOMS_FILLE_AFR);
                nom=randomValue(DataUtils.NOMS_AFR);
            }else{
                System.out.println("gen senegalaise");
                prenom=randomValue(DataUtils.PRENOMS_FILLE_SN);
                nom=randomValue(DataUtils.NOMS_SN);
            }
        }else{
            genre=Genre.MASCULIN;
            System.out.println("gen garcon");
            if(Math.random()< tauxEtrangers){
                System.out.println("gen etranger");
                prenom=randomValue(DataUtils.GARCONS_AFR);
                nom=randomValue(DataUtils.NOMS_AFR);
                isSN=false;
            }else{
                System.out.println("gen senegalais");
                prenom=randomValue(DataUtils.PRENOMS_GARCON_SN);
                nom=randomValue(DataUtils.NOMS_SN);
            }
        }
        Etudiant e=new Etudiant();
        e.setPrenom(prenom);
        e.setGenre(genre);
        e.setNom(nom);
        e.setNiveau(1 + new Random().nextInt(5));
        e.setIsSn(isSN);
        String email=(prenom+"."+nom+num+"@ept.edu.sn").toLowerCase();
        email=email.replaceAll("\\s", "");
        email=email.replaceAll("[éèê]", "e");
        Contact c=new Contact();
        c.setEmail(email);
        e.setContact(c);
        return e;
    }

    public static String randomValue(String[] tab){
        Random rand= new Random();
        int pos=rand.nextInt(tab.length);
        return tab[pos];
        //return tab[new Random().nextInt(tab.length)];
    }
}
