package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;
import org.arinfo.easystation.features.gestionServiceAuto.dto.HuileDTO;

@Getter
public class HuileRequest {
    private HuileDTO huileDTO;
    private Long fournisseurId;
}
