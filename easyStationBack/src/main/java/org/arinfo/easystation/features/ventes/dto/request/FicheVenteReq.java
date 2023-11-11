package org.arinfo.easystation.features.ventes.dto.request;

import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.gestionCarburant.dto.request.bilanEnMatier.BilanEnMatiereRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.sortiePompeRequest.SaveSortiePompeRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.CreditDebitRequest;
import org.arinfo.easystation.features.hr.dto.request.DebitCreditEmployeReq;

import java.util.List;
@Getter
@Setter
public class FicheVenteReq {
    private double renduCarburant;
    private double renduAutoService;
    private List<BilanEnMatiereRequest> bilanEnMatiereRequestList;
    private List<DebitCreditEmployeReq> debitCreditEmployeReqs;
    private List<CreditDebitRequest> creditDebitRequests;
    private List<SaveSortiePompeRequest> sortiePompeRequests;
    private List<VenteHuileRequest> venteHuileRequests;
    private List<CaisseReq> caisseReqs;
}
