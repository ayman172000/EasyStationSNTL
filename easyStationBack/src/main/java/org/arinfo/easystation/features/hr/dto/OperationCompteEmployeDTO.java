package org.arinfo.easystation.features.hr.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OperationCompteEmployeDTO {
    private Long operationId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOperation;
    @Enumerated(EnumType.STRING)
    private typeOperationDC typeOperation;
    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement;
    private Double montant;
    private OriginOperation fromWhat;
    private String description;
    private boolean indexer;
    //private CompteDTO compte;
    private EmployeeDTO employee;
    //private FicheVenteJourDTO ficheVenteJour;
}
