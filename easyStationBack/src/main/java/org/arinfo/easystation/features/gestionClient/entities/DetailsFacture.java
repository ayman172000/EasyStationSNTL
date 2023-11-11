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
public class DetailsFacture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long detailsFactureId;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Facture facture;
    private double quantite;
    private float remise;

}
