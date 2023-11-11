package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;

@Getter
public class LigneCommandeRequest {
    private long commandeId;
    private long productId;
    private Long qte;
}
