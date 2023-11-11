package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;


@Getter
public class OperationFournisseurRequest {
    private typeOperationDC type;
    private TypePaiement typePaiement;
    private Long fournisseurId;
    private Double montant;
}
