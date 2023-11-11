package org.arinfo.easystation.features.core.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.entities.Caisse;
import org.arinfo.easystation.features.gestionCarburant.dto.BilanEnMatiereDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.SortiePompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.VenteCarburantDirectDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.BilanEnMatiere;
import org.arinfo.easystation.features.gestionCarburant.entities.SortiePompe;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.VenteHuilePompisteDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.arinfo.easystation.features.hr.dto.OperationCompteEmployeDTO;
import org.arinfo.easystation.features.hr.entities.OperationCompteEmploye;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class FicheVenteJourDTO {

    private String ficheId;
    private Date date;
    private List<SortiePompeDTO> sortiePompes;
    private double totalCarburantVendu;
    private double totalCarburantVenduEspeces;
    private double totalCarburantVenduCarte_Guichet;
    private double totalCarburantVenduCarte_Fidelite;
    private double totalCarburantVenduCheque;
    private double totalCarburantVenduVingnette;
    private double totalCarburantVenduClientEnCompte;
    private List<OperationServiceDTO> operationServices;
    private double totalOperationService;
    private double totalOperationServiceVenduEspeces;
    private double totalOperationServiceVenduCarte_Guichet;
    private double totalOperationServiceVenduCarte_Fidelite;
    private double totalOperationServiceVenduCheque;
    private double totalOperationServiceVenduVingnette;
    private double totalOperationServiceVenduClientEnCompte;
    private List<OperationCompteDTO> operationComptes;
    private double totalClientCompteDebit;
    private double totalClientCompteCredit;
    private double renduCarburantEspece;
    private double renduOperationServiceEspece;


    private List<VenteCarburantDirectDTO> venteCarburantDirects;

    private double restCarburantEspece;
    private double restOperationServiceEspece;


    private List<BilanEnMatiereDTO> bilanEnMatieres;

    private List<OperationCompteEmployeDTO> operationCompteEmployes;

    private List<VenteHuilePompisteDTO> venteHuilePompistes;
    private double totalHuileVenduEspeces;
    private double totalHuileVenduCarte_Guichet;
    private double totalHuileVenduCarte_Fidelite;
    private double totalHuileVenduCheque;
    private double totalHuileVenduVingnette;
    private double totalHuileVenduClientEnCompte;

    private double totalHuile;
    private double totalCarburantEtHuile;
    private List<CaisseDTO> caisses;


}
