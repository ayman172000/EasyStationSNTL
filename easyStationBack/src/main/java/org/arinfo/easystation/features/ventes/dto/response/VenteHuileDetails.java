package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VenteHuileDetails {
    private double totalHuileVenduEspeces;
    private double totalHuileVenduCarte_Guichet;
    private double totalHuileVenduCarte_Fidelite;
    private double totalHuileVenduCheque;
    private double totalHuileVenduVingnette;
    private double totalHuileVenduClientEnCompte;
}
