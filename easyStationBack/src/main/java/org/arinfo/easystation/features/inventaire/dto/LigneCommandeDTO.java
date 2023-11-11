package org.arinfo.easystation.features.inventaire.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.inventaire.entities.Commande;

import javax.persistence.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class LigneCommandeDTO {
    private Long id;
    private CommandeDTO commande;
    private ProductDTO product;
    private Long quantiteDemande;
    private Long quantiteRecu;
    private Long quantiteDepoter;
    private Long quantiteVenduDirectement;
    private boolean loocked;
}
