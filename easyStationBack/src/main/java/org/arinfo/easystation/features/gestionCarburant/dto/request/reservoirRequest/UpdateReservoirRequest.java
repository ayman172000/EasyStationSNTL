package org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UpdateReservoirRequest {
    private Long reservoirId;
    private String nom;
    private double capacite;
}
