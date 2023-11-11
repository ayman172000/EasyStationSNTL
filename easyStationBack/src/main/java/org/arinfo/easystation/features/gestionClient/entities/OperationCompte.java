package org.arinfo.easystation.features.gestionClient.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class OperationCompte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long operationId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOperation;
    @Enumerated(EnumType.STRING)
    private typeOperationDC typeOperation;
    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement;
    private Double montant;
    private FromOperation fromWhat;
    private String description;
    @ManyToOne
    private Compte compte;
    @ManyToOne
    private Employee employee;
    @ManyToOne
    private FicheVenteJour ficheVenteJour;
    private boolean indexer;
}
