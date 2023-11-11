package org.arinfo.easystation.features.gestionCarburant.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PompeDTO {
    private Long pompeId;
    private String nom;
    private double indiceMecanique;
    private double indiceElectronique;
    private boolean melange;
    private ReservoirDTO reservoir;
}
