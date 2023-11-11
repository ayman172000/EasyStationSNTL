package org.arinfo.easystation.features.gestionClient.dto.request;

import lombok.Getter;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.ventes.enums.FromOperation;

@Getter
public class CreditDebitRequest {
    private Long compteId;
    private Long employeId;
    private double montant;
    private String description;
    private FromOperation fromWhat;
    private TypePaiement typePaiement;
    private typeOperationDC typeOperation;
}
