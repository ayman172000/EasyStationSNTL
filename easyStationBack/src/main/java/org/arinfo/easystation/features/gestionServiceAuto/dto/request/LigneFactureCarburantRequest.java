package org.arinfo.easystation.features.gestionServiceAuto.dto.request;

import lombok.Getter;

@Getter
public class LigneFactureCarburantRequest {
    private Long factureId;
    private Long carburantId;
    private double qte;
    private float remise;
}
