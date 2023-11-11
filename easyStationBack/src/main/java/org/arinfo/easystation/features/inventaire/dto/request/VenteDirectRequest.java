package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;

@Getter
public class VenteDirectRequest {
    private long ligneCommandeId;
    private long compteId;
    private long employeId;
    private long qte;
    private TypePaiement typePaiement;
}
