package org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SearchVenteDirectRequest {
    private Date date;
    private Double montant;
    private String client;
    private Long commande;
}
