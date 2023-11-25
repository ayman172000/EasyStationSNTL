package org.arinfo.easystation.features.inventaire.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commandeId;
    @Column(unique = true)
    private String refCommande;
    private Date dateCommande;
    @Enumerated(EnumType.STRING)
    private TypeCommande typeCommande;
    @ManyToOne
    private Fournisseur fournisseur;
    @Enumerated(EnumType.STRING)
    private EtatCommande etatCommande;
    @OneToMany(mappedBy = "commande")
    private List<LigneCommande> ligneCommandes=new ArrayList<>();


    @OneToOne
    private VenteCarburantDirect venteCarburantDirect;
    @Column(unique = true)
    private String factureN;
    @Column(unique = true)
    private String livraissonN;
    private String matCam;
    private String matChauf;
    private String transport;
    private String description;

}
