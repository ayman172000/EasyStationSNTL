package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;

import java.util.Map;

@Getter
public class DepotageCarburantRequest {
    private Map<Long,Double> reservoirQte;
    private Long ligneId;
}
