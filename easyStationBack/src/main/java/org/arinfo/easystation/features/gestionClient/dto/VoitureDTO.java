package org.arinfo.easystation.features.gestionClient.dto;

import lombok.*;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.enums.CategorieVoiture;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;

import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VoitureDTO {
    private long voitureId;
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
    private ClientDTO client;
}
