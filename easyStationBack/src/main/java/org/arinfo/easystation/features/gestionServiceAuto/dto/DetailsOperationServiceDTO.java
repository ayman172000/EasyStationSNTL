package org.arinfo.easystation.features.gestionServiceAuto.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;

import javax.persistence.ManyToOne;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetailsOperationServiceDTO {
    private Long DetailsOperationServiceId;
    private ProductDTO product;
    private OperationServiceDTO operationService;
    private int quantite;
    private float remise;
}
