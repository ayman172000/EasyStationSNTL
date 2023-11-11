package org.arinfo.easystation.features.ventes.service;

import org.arinfo.easystation.features.core.dto.CaisseDTO;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.PompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.SortiePompeDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.VenteHuilePompisteDTO;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.inventaire.exceptions.InventaireException;
import org.arinfo.easystation.features.ventes.dto.request.FicheVenteReq;
import org.arinfo.easystation.features.ventes.dto.request.ReglementCaisseReq;
import org.arinfo.easystation.features.ventes.dto.request.VenteHuileRequest;
import org.arinfo.easystation.features.ventes.dto.response.FicheVenteResponse;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.arinfo.easystation.features.ventes.exceptions.VenteException;

import java.util.List;

public interface VenteService {
    FicheVenteJourDTO calculeFiche(FicheVenteJourDTO fiche);

    FicheVenteResponse getFiche(String id) throws VenteException;

    List<FicheVenteJourDTO> getAll();

    List<SortiePompeDTO> getAllByIndexer();

    List<OperationCompte> getAllOperationCompteByIndexer();

    List<OperationServiceDTO> getAllOperationServiceByIndexer();

    List<OperationCompteDTO> findAllOperationByIndexerAndFromWhat(FromOperation fromOperation, boolean flag);

    FicheVenteJourDTO saveFiche(FicheVenteReq req) throws VenteException;
    List<PompeDTO> getAllPompeByIndexer();

    VenteHuilePompisteDTO saveVenteHuilePompiste(VenteHuileRequest request) throws InventaireException, GestionServicesAutoException, GestionClientException;

    void setIndexerOfVHP(long id);

    CaisseDTO reglerCaisse(ReglementCaisseReq caisseReq) throws VenteException;
}
