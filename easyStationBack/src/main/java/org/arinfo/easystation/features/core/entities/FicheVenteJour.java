package org.arinfo.easystation.features.core.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.entities.BilanEnMatiere;
import org.arinfo.easystation.features.gestionCarburant.entities.SortiePompe;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.arinfo.easystation.features.hr.entities.OperationCompteEmploye;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Getter @Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class FicheVenteJour {
    @Id
    private String ficheId;
    private Date date;
    @OneToMany
    private List<SortiePompe> sortiePompes;
    private double totalCarburantVendu;
    private double totalCarburantVenduEspeces;
    private double totalCarburantVenduCarte_Guichet;
    private double totalCarburantVenduCarte_Fidelite;
    private double totalCarburantVenduCheque;
    private double totalCarburantVenduVingnette;
    private double totalCarburantVenduClientEnCompte;
    @OneToMany
    private List<OperationService> operationServices;
    private double totalOperationService;
    private double totalOperationServiceVenduEspeces;
    private double totalOperationServiceVenduCarte_Guichet;
    private double totalOperationServiceVenduCarte_Fidelite;
    private double totalOperationServiceVenduCheque;
    private double totalOperationServiceVenduVingnette;
    private double totalOperationServiceVenduClientEnCompte;
    @OneToMany
    private List<OperationCompte> operationComptes;
    private double totalClientCompteDebit;
    private double totalClientCompteCredit;
    private double renduCarburantEspece;
    private double renduOperationServiceEspece;


    @OneToMany
    private List<VenteCarburantDirect> venteCarburantDirects;

    private double restCarburantEspece;
    private double restOperationServiceEspece;


    @OneToMany
    private List<BilanEnMatiere> bilanEnMatieres;

    @OneToMany
    private List<OperationCompteEmploye> operationCompteEmployes;

    @OneToMany
    private List<VenteHuilePompiste> venteHuilePompistes;
    private double totalHuileVenduEspeces;
    private double totalHuileVenduCarte_Guichet;
    private double totalHuileVenduCarte_Fidelite;
    private double totalHuileVenduCheque;
    private double totalHuileVenduVingnette;
    private double totalHuileVenduClientEnCompte;

    private double totalHuile;
    private double totalCarburantEtHuile;
    @OneToMany
    private List<Caisse> caisses;


}
