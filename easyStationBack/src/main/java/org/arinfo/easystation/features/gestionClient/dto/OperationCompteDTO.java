package org.arinfo.easystation.features.gestionClient.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.gestionClient.entities.Compte;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class OperationCompteDTO {
    private Long operationId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOperation;
    @Enumerated(EnumType.STRING)
    private typeOperationDC typeOperation;
    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement;
    private Double montant;
    private OriginOperation fromWhat;
    private String description;
    private CompteDTO compte;
    private EmployeeDTO employee;
    private FicheVenteJourDTO ficheVenteJour;
    private boolean indexer;
}
