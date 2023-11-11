package org.arinfo.easystation.features.hr.dto.request;

import lombok.Getter;

@Getter
public class DebitCreditEmployeReq {
    private double montant;
    private String description;
    private Long compteId;
}
