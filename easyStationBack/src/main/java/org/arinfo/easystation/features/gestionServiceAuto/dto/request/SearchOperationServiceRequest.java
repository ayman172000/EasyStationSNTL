package org.arinfo.easystation.features.gestionServiceAuto.dto.request;

import lombok.*;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.gestionServiceAuto.enums.EtatOperation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class SearchOperationServiceRequest {
    private Date date;
    private String client;
    private String voiture;
    private String operateur;
    private EtatOperation status;
}
