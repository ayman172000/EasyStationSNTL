package org.arinfo.easystation.features.gestionClient.services;

import org.arinfo.easystation.features.analytics.dto.request.ClientRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SearchClientRequest;
import org.arinfo.easystation.features.gestionClient.dto.ClientDTO;
import org.arinfo.easystation.features.gestionClient.dto.CompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.VoitureDTO;
import org.arinfo.easystation.features.gestionClient.dto.request.SearchVoitureRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.VoitureRequest;
import org.arinfo.easystation.features.gestionClient.dto.response.ClientPagination;
import org.arinfo.easystation.features.gestionClient.dto.response.VoiturePagination;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.ventes.enums.FromOperation;

import java.util.Date;
import java.util.List;

public interface GestionClient {
    //client
    ClientDTO saveClient(ClientRequest request);
    ClientDTO updateClient(ClientDTO clientDTO) throws GestionClientException;
    void deleteClient(Long clientId) throws GestionClientException, GestionServicesAutoException;
    ClientDTO getClient(Long clientId) throws GestionClientException, GestionServicesAutoException;
    ClientPagination searchClient(int page, int size, String sort, String sortBy, SearchClientRequest request);
    List<ClientDTO> getListClient();
    //client


    //compte
    CompteDTO saveAccount(Long clientId, double palfon) throws GestionClientException, GestionServicesAutoException;
    CompteDTO updateAccount(CompteDTO compteDTO) throws GestionClientException;
    CompteDTO getAccount(Long compteId) throws GestionClientException, GestionServicesAutoException;
    List<CompteDTO> getClientAccount(Long clientId) throws GestionClientException, GestionServicesAutoException;
    List<CompteDTO> getListAccounts();
    void deleteAccount(Long accountId) throws GestionClientException, GestionServicesAutoException;
    //compte

    //operationCompte
    OperationCompteDTO debit (Long compteId, Long employeId, double montant, String description, FromOperation from_What, TypePaiement typePaiement) throws GestionClientException, GestionServicesAutoException;
    OperationCompteDTO credit (Long compteId, Long employeId, double montant, String description, FromOperation from_What, TypePaiement typePaiement) throws GestionClientException, GestionServicesAutoException;
    List<OperationCompteDTO> getHistory(Long compteId) throws GestionClientException, GestionServicesAutoException;

    List<OperationCompteDTO> findAllByDate(Date date);

    List<OperationCompte> getAllByIndexer();

    OperationCompteDTO setIndexer(Long id) throws GestionClientException, GestionServicesAutoException;

    List<OperationCompteDTO> getAllDebitOperation(String type);

    List<OperationCompteDTO> getAllCreditOperation(String type);


    List<OperationCompteDTO> findAllOperationServiceByIndexerAndFromWhat(FromOperation fromOperation, boolean indexer);

    List<OperationCompteDTO> findAllOperationCarburantByIndexerAndFromWhat(FromOperation fromOperation, boolean indexer);
    List<OperationCompteDTO> getEtatCompteByIntervale(long compteid,Date d1,Date d2) throws GestionClientException, GestionServicesAutoException;

    //voiture
    /*
     * modifier voiture
     */
    VoitureDTO getVoiture(long voitureId) throws GestionClientException, GestionServicesAutoException;

    List<VoitureDTO> getAllVoiture();

    VoiturePagination getAllVoitureByClient(int page, int size, String sortDirection, String sortBy, long clientId) throws GestionClientException, GestionServicesAutoException;

    void deleteVoiture(long voitureId) throws GestionClientException, GestionServicesAutoException;

    VoitureDTO saveVoiture(VoitureRequest voitureRequest) throws GestionClientException, GestionServicesAutoException;

    VoitureDTO updateVoiture(Long voitureId,VoitureRequest voitureDTO) throws GestionClientException;

    VoiturePagination searchVoiture(int page, int size, String sortDirection, String sortBy, SearchVoitureRequest request);
    //operationCompte
}
