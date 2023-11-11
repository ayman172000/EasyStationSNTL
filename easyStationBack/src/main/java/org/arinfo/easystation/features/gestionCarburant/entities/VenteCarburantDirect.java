package org.arinfo.easystation.features.gestionCarburant.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.inventaire.entities.Commande;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Getter @Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class VenteCarburantDirect {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double montant;
    private boolean indexer;
    @ManyToOne
    private Client client;
    @OneToOne
    private Commande commande;
    @ManyToOne
    private FicheVenteJour ficheVenteJour;
}
