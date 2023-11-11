package org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ChangementPrixCarburantRequest {
    private Long carburantId;
    private double price;
}
