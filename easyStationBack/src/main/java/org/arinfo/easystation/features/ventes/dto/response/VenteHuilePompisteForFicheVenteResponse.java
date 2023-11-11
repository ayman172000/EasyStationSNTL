package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VenteHuilePompisteForFicheVenteResponse {
    private String pompisteName;
    private String productName;
    private long qte;
    private double montant;
}
