package org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest;

import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.gestionCarburant.enums.TypeCarburant;


@Getter
@Setter
public class SearchPompeDTO {
    private String nom;
    private Double indice;
    private String reservoir;
    private TypeCarburant carburant;
    private Boolean melange;
}
