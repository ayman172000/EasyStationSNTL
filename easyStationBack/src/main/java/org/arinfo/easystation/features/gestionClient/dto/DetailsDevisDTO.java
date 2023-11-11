package org.arinfo.easystation.features.gestionClient.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.gestionClient.entities.Devis;

import javax.persistence.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetailsDevisDTO {
    private Long detailsDevisId;
    private ProductDTO product;
    private DevisDTO devis;
    private int quantite;
    private float remise;

}
