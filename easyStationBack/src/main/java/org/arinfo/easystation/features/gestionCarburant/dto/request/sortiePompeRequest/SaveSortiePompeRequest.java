package org.arinfo.easystation.features.gestionCarburant.dto.request.sortiePompeRequest;

import lombok.Getter;

@Getter
public class SaveSortiePompeRequest {
    private Long pompeId;
    private Long pompisteId;
    private double indice;
    private double indiceMeca;
}
