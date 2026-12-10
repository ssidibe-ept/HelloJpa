package sn.edu.ept;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "region")
public class Region {
    @EmbeddedId
    private RegionId id;

    @Column(nullable = false)
    private String nom;

}