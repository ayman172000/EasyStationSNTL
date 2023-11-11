package org.arinfo.easystation.features.gestionCarburant.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

@Getter
@Setter
public class BilanEnMatiereDTO {
    private Long id;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private Double quantiteReel;
    private Double quantitetheorique;
    private double ecart;
    private ReservoirDTO reservoir;
    //private FicheVenteJour ficheVenteJour;
    private boolean indexer;
}
