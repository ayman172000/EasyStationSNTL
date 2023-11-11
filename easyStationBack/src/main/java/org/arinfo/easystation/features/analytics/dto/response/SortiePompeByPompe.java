package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class SortiePompeByPompe {
    private String pompe;
    private Double total;
}
