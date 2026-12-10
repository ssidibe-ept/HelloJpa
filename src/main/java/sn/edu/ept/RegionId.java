package sn.edu.ept;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Embeddable
public class RegionId {
    private String code;

    private String  codePays;
}
