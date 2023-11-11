package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;

@Getter
public class DepotageRequest {
    private Long ligneId;
    private Long depotId;
    private Long qte;
}
