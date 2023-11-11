package org.arinfo.easystation.features.gestionClient.dto.request;

import lombok.Data;
import lombok.Getter;
import org.arinfo.easystation.features.gestionClient.enums.CategorieVoiture;

@Getter
public class VoitureRequest {
    private String matricule;
    private String numeroChassis;
    private String model;
    private String marque;
    private long contourKilometrage;
    private CategorieVoiture categorieVoiture;
    private String carburant;
    private boolean isHybride;
    private int nombreCylindre;
    private int puissanceFiscale;
    private long clientId;
}
