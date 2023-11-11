package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BilanEnMatieresForFicheVenteResponse {
    private String reservoirName;
    private double qteReel;
    private double qtethr;
    private double ecart;
}
