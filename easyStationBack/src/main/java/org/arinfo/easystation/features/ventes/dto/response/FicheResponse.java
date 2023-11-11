package org.arinfo.easystation.features.ventes.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.Date;

@Builder
@AllArgsConstructor
public class FicheResponse {
    private String id;
    private Date date;
}
