package org.arinfo.easystation.features.pdf_generator.dto.request;

import lombok.Getter;

import java.util.Date;

@Getter
public class GenerateSituationAccountReq {
    private Long compteId;
    private Date from;
    private Date to;
}
