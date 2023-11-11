package org.arinfo.easystation.features.gestionClient.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SearchVoitureRequest {
    private String matricule;
    private String numeroChassis;
    private String model;
    private Long contourKilometrage;
    private String carburant;
}
