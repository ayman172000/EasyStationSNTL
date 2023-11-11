package org.arinfo.easystation.features.gestionClient.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionClient.enums.RaisonSociale;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;
    private String nomComplet;
    private RaisonSociale raisonSocial;
    private String ice;
    private String RC;
    private String identifiantFiscal;
    private String telephone;
    private String addresseMail;
    private String addresse;
    private String representantSte;
    private String telrepresentant;
    /*@OneToMany(mappedBy = "compteId")
    private List<Compte> comptes=new ArrayList<>();*/
    @OneToOne
    private Compte compte;
    @OneToMany(mappedBy = "client")
    private List<OperationService> operationServices=new ArrayList<>();
    @OneToMany(mappedBy ="client")
    private List<Devis> devis=new ArrayList<>();
    @OneToMany(mappedBy = "client")
    private List<VenteCarburantDirect> venteCarburantDirects=new ArrayList<>();
    @OneToMany(mappedBy = "client")
    private List<Voiture>  voitures=new ArrayList<>();
    @OneToMany
    private List<VenteHuilePompiste> venteHuilePompistes=new ArrayList<>();
}
