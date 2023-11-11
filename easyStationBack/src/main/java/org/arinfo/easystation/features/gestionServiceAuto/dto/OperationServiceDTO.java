package org.arinfo.easystation.features.gestionServiceAuto.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.gestionClient.dto.ClientDTO;
import org.arinfo.easystation.features.gestionClient.dto.VoitureDTO;
import org.arinfo.easystation.features.gestionServiceAuto.enums.EtatOperation;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OperationServiceDTO {
    private Long OperationServiceId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double totalApayer;
    private boolean indexer;
    private boolean factured;
    private VoitureDTO voiture;
    @Enumerated(EnumType.STRING)
    private EtatOperation etatOperation;
    private ClientDTO client;
    private OperateurDTO operateur;
    //private FicheVenteJourDTO ficheVenteJour;
}
