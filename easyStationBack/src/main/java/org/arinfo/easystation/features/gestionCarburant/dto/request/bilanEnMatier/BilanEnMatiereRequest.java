package org.arinfo.easystation.features.gestionCarburant.dto.request.bilanEnMatier;

import lombok.Getter;
import lombok.Setter;

@Getter
public class BilanEnMatiereRequest {
    private double quantiteReel;
    private double quantiteTheorique;
    private long reservoirId;
}
