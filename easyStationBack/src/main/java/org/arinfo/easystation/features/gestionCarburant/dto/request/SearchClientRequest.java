package org.arinfo.easystation.features.gestionCarburant.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.enums.RaisonSociale;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SearchClientRequest {
    private String nomComplet;
    private String ice;
    private RaisonSociale raisonSocial;
    private String addresseMail;
    private String representantSte;
    private String telrepresentant;
}
