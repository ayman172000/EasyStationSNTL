package org.arinfo.easystation.features.ventes.dto.request;

import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;

@Getter
@Setter
public class VenteHuileRequest {
    private long employeId;
    private long compteId;
    private TypePaiement typePaiement;
    private long depotId;
    private long productId;
    private Long quantite;
}
