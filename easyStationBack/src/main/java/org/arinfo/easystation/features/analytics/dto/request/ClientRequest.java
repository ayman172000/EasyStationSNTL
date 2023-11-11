package org.arinfo.easystation.features.analytics.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.arinfo.easystation.features.gestionClient.enums.RaisonSociale;

@Getter
@AllArgsConstructor
public class ClientRequest {
    private Long clientId;
    private String nomComplet;
    private RaisonSociale raisonSocial;
    private String ice;
    private String RC;
    private String identifiantFiscal;
    private String telephone;
    private String addresseMail;
    private String addresse;
    private String representantSte;
    private String telrepresentant;
    private Double plafon;
}
