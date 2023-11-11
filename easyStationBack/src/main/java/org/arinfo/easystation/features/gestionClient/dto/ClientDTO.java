package org.arinfo.easystation.features.gestionClient.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.enums.RaisonSociale;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientDTO {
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
}
