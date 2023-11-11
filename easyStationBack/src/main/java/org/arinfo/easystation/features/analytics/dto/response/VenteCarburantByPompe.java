package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class VenteCarburantByPompe {
    private String pompeName;
    private Double total;
}
