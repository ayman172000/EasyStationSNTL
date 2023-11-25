package org.arinfo.easystation.features.core.entities;

import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionClient.entities.DetailsDevis;
import org.arinfo.easystation.features.gestionServiceAuto.entities.DetailsOperationService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.arinfo.easystation.features.inventaire.entities.LigneCommande;
import org.arinfo.easystation.features.inventaire.entities.Stock;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
//@DiscriminatorColumn(name = "type",discriminatorType = DiscriminatorType.STRING,length = 10)
@Inheritance(strategy = InheritanceType.JOINED)
public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idProduit;
    @Column(unique = true)
    private String nom;
    private double cout;
    private double prix;
    private double remiseSntl;
    private String codeSntl;
    @Column(unique = true)
    private String ref;
    private boolean service;
    @OneToMany(mappedBy = "product")
    private List<DetailsOperationService> operationServiceList;
    @OneToMany(mappedBy = "product")
    private List<DetailsDevis> detailsDevisList;
    @OneToMany(mappedBy = "product")
    private  List<Stock> stocks;
    @OneToMany(mappedBy = "product")
    private List<LigneCommande> ligneCommandes;
    @OneToMany(mappedBy = "product")
    private List<VenteHuilePompiste> venteHuilePompistes;
}
