package org.arinfo.easystation.features.inventaire.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.arinfo.easystation.features.inventaire.entities.Fournisseur;
import org.arinfo.easystation.features.inventaire.entities.LigneCommande;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommandeDTO {
    private Long commandeId;
    private Date dateCommande;
    private String refCommande;
    @Enumerated(EnumType.STRING)
    private TypeCommande typeCommande;
    private FournisseurDTO fournisseur;
    @Enumerated(EnumType.STRING)
    private EtatCommande etatCommande;
    //private VenteCarburantDirect venteCarburantDirect;
    private String factureN;
    private String livraissonN;
    private String matCam;
    private String matChauf;
    private String transport;
    private String description;

}
