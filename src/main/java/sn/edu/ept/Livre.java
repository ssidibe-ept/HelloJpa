package sn.edu.ept;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Livre {
    @Id
    private Integer id;

    private String codeQr;

    private String nom;

    private LocalDateTime dateAcquisition;
}
