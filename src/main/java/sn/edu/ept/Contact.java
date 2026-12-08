package sn.edu.ept;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Contact {
    private String adresse;
    @Column(nullable = false, unique = true)
    private String email;
    private String telPerso;
    private String telPro;
}