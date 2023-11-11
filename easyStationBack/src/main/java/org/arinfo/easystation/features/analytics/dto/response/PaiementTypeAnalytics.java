package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PaiementTypeAnalytics {
    private TypePaiement typePaiment;
    private Double montant;
}
