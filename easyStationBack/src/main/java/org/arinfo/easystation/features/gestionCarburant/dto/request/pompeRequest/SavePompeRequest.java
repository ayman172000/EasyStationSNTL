package org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest;

import lombok.Getter;

@Getter
public class SavePompeRequest {
    private String nom;
    private double indice ;
    private double indiceMecanique;
    private boolean melange;
    private Long reservoirId;
}
