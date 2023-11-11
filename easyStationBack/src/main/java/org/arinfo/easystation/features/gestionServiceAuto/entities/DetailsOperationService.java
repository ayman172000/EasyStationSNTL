package org.arinfo.easystation.features.gestionServiceAuto.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Product;

import javax.persistence.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class DetailsOperationService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long DetailsOperationServiceId;
    @ManyToOne
    private Product product;
    @ManyToOne
    private OperationService operationService;
    private int quantite;
    private float remise;
}
