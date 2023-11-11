package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VenteCarburantDetails {
    private double totalCarburantVendu;
    private double totalCarburantVenduEspeces;
    private double totalCarburantVenduCarte_Guichet;
    private double totalCarburantVenduCarte_Fidelite;
    private double totalCarburantVenduCheque;
    private double totalCarburantVenduVingnette;
    private double totalCarburantVenduClientEnCompte;
}
