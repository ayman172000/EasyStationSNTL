package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;

@Getter
public class initialCommandeRequest {
    private Long fournisseurId;
    private String refCommande;
    private TypeCommande typeCommande;
}
