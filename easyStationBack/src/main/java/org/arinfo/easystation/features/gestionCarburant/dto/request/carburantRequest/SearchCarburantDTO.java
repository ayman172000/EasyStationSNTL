package org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SearchCarburantDTO {
    private String nom;
    private Double cout;
    private Double prix;
    private String ref;
}
