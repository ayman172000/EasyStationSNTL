package org.arinfo.easystation.features.core.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Getter
@NoArgsConstructor
public class VignetteReq {
    @JsonProperty("NULERO_BON")
    private String NULERO_BON;

    @JsonProperty("DATE_BON")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private String DATE_BON;

    @JsonProperty("MATRICULE")
    private String MATRICULE;

    @JsonProperty("KILOMETRAGE")
    private String KILOMETRAGE;

    @JsonProperty("PRODUIT")
    private int PRODUIT;

    @JsonProperty("QUANTITE")
    private Double QUANTITE;

    @JsonProperty("PRIX_U")
    private Double PRIX_U;

    @JsonProperty("avecTimber")
    private boolean avecTimber;
}
