package org.arinfo.easystation.features.gestionClient.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.DetailsFacture;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class FactureDTO {
    private Long factureId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double total;
    private String totalEnLettre;
    private String typeFacture;
    private double tauxTVA;
    private ClientDTO client;
    private OperationServiceDTO operationService;
}
