package org.arinfo.easystation.features.inventaire.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Product;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class LigneCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Commande commande;
    @ManyToOne
    //@JsonProperty()
    private Product product;
    private Long quantiteDemande;
    private Long quantiteRecu;
    private Long quantiteDepoter;
    private Long quantiteVenduDirectement;
    private boolean loocked;
}
