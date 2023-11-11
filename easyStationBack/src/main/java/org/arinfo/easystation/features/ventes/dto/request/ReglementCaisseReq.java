package org.arinfo.easystation.features.ventes.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReglementCaisseReq {
    private Long caisseId;
    private double rendu;
}
