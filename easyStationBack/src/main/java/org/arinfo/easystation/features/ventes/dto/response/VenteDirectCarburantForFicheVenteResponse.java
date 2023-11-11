package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VenteDirectCarburantForFicheVenteResponse {
    private Date date;
    private String commande;
    private String customerName;
    private double montant;
}
