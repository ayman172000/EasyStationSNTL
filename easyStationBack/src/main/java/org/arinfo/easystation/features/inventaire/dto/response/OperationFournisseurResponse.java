package org.arinfo.easystation.features.inventaire.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Builder
@Getter
@Setter
public class OperationFournisseurResponse {
    private Date date;
    private String type;
    private String typePaiment;
    private String description;
    private double montant;
}
