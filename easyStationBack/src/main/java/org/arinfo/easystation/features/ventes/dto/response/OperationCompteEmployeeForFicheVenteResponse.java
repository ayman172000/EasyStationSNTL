package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OperationCompteEmployeeForFicheVenteResponse {
    private long numeroOperation;
    private String typeOperation;
    private double montant;
    private String description;
}
