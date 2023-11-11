package org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest;

import lombok.Getter;

@Getter
public class SaveReservoirRequest {
    private String nom;
    private double capacite;
    private Long carburantId;
}
