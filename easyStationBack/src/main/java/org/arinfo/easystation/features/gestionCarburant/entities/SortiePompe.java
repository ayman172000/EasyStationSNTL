package org.arinfo.easystation.features.gestionCarburant.entities;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@ToString
public class SortiePompe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ids;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double lastIndex;
    private double curentIndex;
    private double totalVendueEnLitre;
    private double totalVendueEnDh;
    @ManyToOne
    private Pompe pompe;
    @ManyToOne
    private Pompiste pompistes;
    private boolean indexer;
}
