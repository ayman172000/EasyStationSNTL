package org.arinfo.easystation.features.inventaire.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.inventaire.entities.Depot;

import javax.persistence.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class StockDTO {
    private Long stockId;
    private ProductDTO product;
    private DepotDTO depot;
    private  Long quantite;
}
