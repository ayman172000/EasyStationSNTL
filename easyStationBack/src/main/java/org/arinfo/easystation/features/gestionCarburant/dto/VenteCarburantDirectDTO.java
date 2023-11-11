package org.arinfo.easystation.features.gestionCarburant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.gestionClient.dto.ClientDTO;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.inventaire.dto.CommandeDTO;
import org.arinfo.easystation.features.inventaire.entities.Commande;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class VenteCarburantDirectDTO {
    private Long id;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double montant;
    private boolean indexer;
    private ClientDTO client;
    private CommandeDTO commande;
    private FicheVenteJourDTO ficheVenteJour;
}
