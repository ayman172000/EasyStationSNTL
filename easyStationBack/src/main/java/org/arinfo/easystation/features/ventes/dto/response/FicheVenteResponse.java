package org.arinfo.easystation.features.ventes.dto.response;

import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FicheVenteResponse {
    private Date date;
    private List<SortiePompeForFicheVenteResponse> sortiePompes=new ArrayList<>();
    private List<VenteDirectCarburantForFicheVenteResponse> venteCarburantDirects=new ArrayList<>();
    private List<VenteHuilePompisteForFicheVenteResponse> venteHuilePompistes=new ArrayList<>();
    private List<OperationServiceForFicheVenteResponse> operationServices=new ArrayList<>();
    private List<OperationCompteClientForFicheVenteResponse> operationComptes=new ArrayList<>();
    private List<OperationCompteEmployeeForFicheVenteResponse> operationCompteEmployes=new ArrayList<>();
    private List<BilanEnMatieresForFicheVenteResponse> bilanEnMatieres=new ArrayList<>();
    private List<CaisseForFicheVenteResponse> caisses=new ArrayList<>();
    private VenteCarburantDetails venteCarburantDetails;
    private VenteHuileDetails venteHuileDetails;
    private VenteOperationServiceDetails venteOperationServiceDetails;
}
