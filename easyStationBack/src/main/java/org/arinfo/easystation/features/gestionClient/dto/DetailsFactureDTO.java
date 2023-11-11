package org.arinfo.easystation.features.gestionClient.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.gestionClient.entities.Facture;

import javax.persistence.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetailsFactureDTO {
    private Long detailsFactureId;
    private ProductDTO product;
    private FactureDTO facture;
    private double quantite;
    private float remise;

}
