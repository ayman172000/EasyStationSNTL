package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.gestionCarburant.enums.TypeCarburant;

@AllArgsConstructor
@Getter
@Setter
public class VenteCarburantByCarburantType {
    private TypeCarburant type;
    private Double total;
}
