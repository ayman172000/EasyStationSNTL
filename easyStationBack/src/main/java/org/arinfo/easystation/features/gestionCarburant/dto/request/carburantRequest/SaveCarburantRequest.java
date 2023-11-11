package org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import org.arinfo.easystation.features.gestionCarburant.enums.TypeCarburant;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@AllArgsConstructor
@ToString
public class SaveCarburantRequest {
    private String nom;
    private double cout;
    private double prix;
    private double remiseSntl;
    private String codeSntl;
    private String ref;
    @Enumerated(EnumType.STRING)
    private TypeCarburant typeCarburant;
    private Long fournisseurId;
}
