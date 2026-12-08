package sn.edu.ept;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("ELEVE INGENIEUR")
public class Etudiant extends Personne{
    private Integer niveau;
    private String filiere;
    private String departement;

}