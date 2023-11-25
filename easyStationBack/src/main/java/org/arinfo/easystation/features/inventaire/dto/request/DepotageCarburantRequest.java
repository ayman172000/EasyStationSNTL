package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class DepotageCarburantRequest {
    private List<ReservoirQte> reservoirQte;
    private Long ligneId;
}
