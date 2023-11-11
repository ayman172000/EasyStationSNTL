package org.arinfo.easystation.features.ventes.dto.response;
import lombok.*;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CaisseForFicheVenteResponse {
    private Date date;
    private String pompisteName;
    private double rendu;
    private double aRendu;
    private double rest;
}
