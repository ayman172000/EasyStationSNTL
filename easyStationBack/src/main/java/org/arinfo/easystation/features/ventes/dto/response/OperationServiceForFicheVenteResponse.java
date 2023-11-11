package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OperationServiceForFicheVenteResponse {
    private String customerName;
    private String operateurName;
    private double montant;
}
