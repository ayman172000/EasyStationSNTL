package org.arinfo.easystation.features.gestionCarburant.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Entity
public class BilanEnMatiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private Double quantiteReel;
    private Double quantitetheorique;
    private double ecart;
    @ManyToOne
    private Reservoir reservoir;
    @ManyToOne
    private FicheVenteJour ficheVenteJour;
    private boolean indexer;
}
