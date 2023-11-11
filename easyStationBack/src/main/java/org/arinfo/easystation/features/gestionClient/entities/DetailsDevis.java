package org.arinfo.easystation.features.gestionClient.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Product;

import javax.persistence.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class DetailsDevis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long detailsDevisId;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Devis devis;
    private int quantite;
    private float remise;

}
