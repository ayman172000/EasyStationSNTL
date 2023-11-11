package org.arinfo.easystation.features.core.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;


import javax.persistence.*;
import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Caisse {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long caisseId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double rendu;
    private double aRendu;
    private double aRendre;
    private double reste;
    @ManyToOne
    private Employee employee;
    @ManyToOne
    private FicheVenteJour ficheVenteJour;
}
