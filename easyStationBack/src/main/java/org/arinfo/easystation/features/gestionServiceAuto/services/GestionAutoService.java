package org.arinfo.easystation.features.gestionServiceAuto.services;

import org.arinfo.easystation.features.gestionClient.dto.DetailsDevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.DetailsFactureDTO;
import org.arinfo.easystation.features.gestionClient.dto.DevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.FactureDTO;
import org.arinfo.easystation.features.gestionClient.entities.Facture;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionServiceAuto.dto.DetailsOperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperateurDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.LigneFactureCarburantRequest;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchDevisFactureRequest;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchOperationServiceRequest;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.utils.ObjectPagination;

import java.util.Date;
import java.util.List;

public interface GestionAutoService {
    OperateurDTO saveOperateur(OperateurDTO operateurDTO) throws GestionServicesAutoException, HRException;
    OperateurDTO updateOperateur(OperateurDTO operateurDTO);
    void deleteOperateur(Long operateurId) throws GestionServicesAutoException;
    OperateurDTO getOperateur(Long operateurId) throws GestionServicesAutoException;
    List<OperateurDTO> getAllOperateur();

    OperationServiceDTO initilialiserOperation(Long operateurId, Long ClientId , Long voitureId ) throws GestionServicesAutoException;
    OperationServiceDTO getOperation(Long OpeartionId) throws GestionServicesAutoException;
    List<OperationServiceDTO> getAllOperations();
    void deleteOperation(Long operationId) throws GestionServicesAutoException;
    OperationServiceDTO updateOperation(OperationServiceDTO operationServiceDTO);
    void cloturerOperation(Long operationId, TypePaiement typePaiement, Long CompteId) throws GestionServicesAutoException, GestionClientException;
    List<OperationServiceDTO> getAllByDate(Date date);
    ObjectPagination<OperationServiceDTO> getAllOperationByVoiture(long voitureId,int page,int size,String sortDirection,String sortBy) throws GestionServicesAutoException;

    List<DetailsOperationServiceDTO> getDetailsOperationService(Long operationId) throws GestionServicesAutoException;
    DetailsOperationServiceDTO insertLigneService(Long operationId, Long productId, Long qte,float remise,Long depotId) throws GestionServicesAutoException;

    DetailsOperationServiceDTO insertServiceToLigneService(Long operationId, Long productId, Long qte,float remise) throws GestionServicesAutoException;

    void deleteServiceFromLigneService(Long operationId) throws GestionServicesAutoException;

    void deleteLigneService(Long operationId, Long productId, Long qte, Long depotId) throws GestionServicesAutoException;

    DetailsOperationServiceDTO updateLigneService(DetailsOperationServiceDTO  detailsOperationServiceDTO);

    List<OperationServiceDTO> getAllBuIndexer();

    OperationServiceDTO setIndexer(Long id) throws GestionServicesAutoException;

    //devis
    ObjectPagination<DevisDTO> getAllDevis(int page,int size,String sortBy,String sortDirection,SearchDevisFactureRequest request);

    List<DetailsDevisDTO> getDetailsDevis(long devisId) throws GestionServicesAutoException;

    //devis
    DevisDTO saveDevis(Long clientId) throws GestionServicesAutoException;

    DetailsDevisDTO insertLigneToDevis(Long devisId, Long productId, int qte,float remise) throws GestionServicesAutoException;

    DetailsDevisDTO updateLigneDevis(DetailsDevisDTO detailsDevisDTO);

    void deleteLigneDevis(Long ligneId) throws GestionServicesAutoException;

    DevisDTO getDevis(Long devisId) throws GestionServicesAutoException;

    void deleteDevis(Long id) throws GestionServicesAutoException;

    //factures
    ObjectPagination<FactureDTO> getAllFacture(int page, int size, String sortBy, String sortDirection, SearchDevisFactureRequest request);

    FactureDTO getFacture(Long id) throws GestionServicesAutoException;

    List<DetailsFactureDTO> getDetailsFacture(Long factureId) throws GestionServicesAutoException;

    Facture saveFct(Facture facture);

    FactureDTO saveFactureOperationService(Long operationId) throws GestionServicesAutoException;

    FactureDTO initialFactureCarburant(Long clientId) throws GestionServicesAutoException;

    FactureDTO saveFactureCarburant(LigneFactureCarburantRequest request) throws GestionServicesAutoException;

    double getTotalFactureByPeriode(Date d1, Date d2);

    List<DetailsFactureDTO> getDetailsFactureByOperation(Long operationId);

    FactureDTO getFactureByOperation(Long operationId) throws GestionServicesAutoException;

    ObjectPagination<OperationServiceDTO> searchOperations(int page, int size, String sortDirection, String sortBy, SearchOperationServiceRequest request);
    //detailsOperation
}
