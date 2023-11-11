package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OperationCompteClientForFicheVenteResponse {
    private String customerName;
    private String typeOperation;
    private double montant;
    private String description;
}
