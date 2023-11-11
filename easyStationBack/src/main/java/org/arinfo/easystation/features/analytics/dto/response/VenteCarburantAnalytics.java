package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class VenteCarburantAnalytics {
    private String produitDesignation;
    private String pompisteLastName;
    private String pompisteFirstName;
    private Double qteEnL;
    private Double montantDH;
}
