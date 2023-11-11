package org.arinfo.easystation.features.hr.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class OperationCompteEmploye {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long operationId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOperation;
    @Enumerated(EnumType.STRING)
    private typeOperationDC typeOperation;
    private Double montant;
    private String description;
    @ManyToOne
    private CompteEmploye compteEmploye;
    @ManyToOne
    private FicheVenteJour ficheVenteJour;
    private boolean indexer;
}
