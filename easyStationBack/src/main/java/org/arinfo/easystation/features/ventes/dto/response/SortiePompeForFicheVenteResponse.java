package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SortiePompeForFicheVenteResponse {
    private String pompisteName;
    private String pompeName;
    private double lastIndex;
    private double currentIndex;
    private double totalVenduL;
    private double totalVenduDh;
}
