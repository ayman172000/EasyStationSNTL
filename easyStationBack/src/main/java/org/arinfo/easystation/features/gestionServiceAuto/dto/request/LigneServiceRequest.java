package org.arinfo.easystation.features.gestionServiceAuto.dto.request;

import lombok.Getter;

@Getter
public class LigneServiceRequest {
    private Long operationId;
    private Long productId;
    private Long qte;
    private float remise;
    private Long depotId;
}
