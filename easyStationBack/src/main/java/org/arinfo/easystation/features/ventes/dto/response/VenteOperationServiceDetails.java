package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VenteOperationServiceDetails {
    private double totalOperationService;
    private double totalOperationServiceVenduEspeces;
    private double totalOperationServiceVenduCarte_Guichet;
    private double totalOperationServiceVenduCarte_Fidelite;
    private double totalOperationServiceVenduCheque;
    private double totalOperationServiceVenduVingnette;
    private double totalOperationServiceVenduClientEnCompte;
}
