package org.arinfo.easystation.features.gestionServiceAuto.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SearchDevisFactureRequest {
    private Date date;
    private Double montant;
    private String client;
}
