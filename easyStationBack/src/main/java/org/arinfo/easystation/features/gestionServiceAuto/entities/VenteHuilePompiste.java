package org.arinfo.easystation.features.gestionServiceAuto.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.gestionClient.entities.Compte;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;


import javax.persistence.*;
import java.util.Date;

@Getter @Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class VenteHuilePompiste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Date date;
    @ManyToOne
    private Product product;
    private Long quantite;
    @ManyToOne
    private Employee employee;
    @ManyToOne
    private Compte compte;
    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement;
    private boolean indexer;
    @ManyToOne
    private FicheVenteJour ficheVenteJour;
}
