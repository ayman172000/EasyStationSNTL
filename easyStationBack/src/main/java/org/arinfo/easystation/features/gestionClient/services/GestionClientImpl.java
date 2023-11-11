package org.arinfo.easystation.features.gestionClient.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.analytics.dto.request.ClientRequest;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.repository.EmployeeRepo;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SearchClientRequest;
import org.arinfo.easystation.features.gestionCarburant.repository.CarburantRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.SortiePompeRepo;
import org.arinfo.easystation.features.gestionClient.dto.ClientDTO;
import org.arinfo.easystation.features.gestionClient.dto.CompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.VoitureDTO;
import org.arinfo.easystation.features.gestionClient.dto.request.SearchVoitureRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.VoitureRequest;
import org.arinfo.easystation.features.gestionClient.dto.response.ClientPagination;
import org.arinfo.easystation.features.gestionClient.dto.response.VoiturePagination;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.Compte;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionClient.entities.Voiture;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionClient.mapper.GestionClientMapper;
import org.arinfo.easystation.features.gestionClient.respository.ClientRepo;
import org.arinfo.easystation.features.gestionClient.respository.CompteRepo;
import org.arinfo.easystation.features.gestionClient.respository.OperationCompteRepo;
import org.arinfo.easystation.features.gestionClient.respository.VoitureRepo;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class GestionClientImpl implements GestionClient {
    private ClientRepo clientRepo;
    private CarburantRepo carburantRepo;
    private CompteRepo compteRepo;
    private OperationCompteRepo operationCompteRepo;

    private SortiePompeRepo sortiePompeRepo;
    private VoitureRepo voitureRepo;
    private EmployeeRepo employeeRepo;
    private final String ERROR_TEXT_CLIENT="Client introuvable !!!";
    private final String ERROR_TEXT_EMPLOYE="Employe(e) introuvable !!!";
    private final String ERROR_TEXT_COMPTE="Compte introuvable !!!";
    private final String ERROR_TEXT_OPERATION="Operation introuvable !!!";
    private final String ERROR_TEXT_VOITURE="Voiture introuvable !!!";
    private final String ERROR_TEXT_PLAFON_COMPTE="plafon compte doit avoir une valeur positive";
    private final String ERROR_TEXT_SOLDE_COMPTE="solde insufficient";

    @Override
    public ClientDTO saveClient(ClientRequest request) {
        Client client=Client.builder()
                .RC(request.getRC())
                .ice(request.getIce())
                .telrepresentant(request.getTelrepresentant())
                .telephone(request.getTelephone())
                .nomComplet(request.getNomComplet())
                .raisonSocial(request.getRaisonSocial())
                .representantSte(request.getRepresentantSte())
                .addresse(request.getAddresse())
                .identifiantFiscal(request.getIdentifiantFiscal())
                .addresseMail(request.getAddresseMail())
                .build();
        Client save = clientRepo.save(client);
        Compte compte=new Compte();
        compte.setClient(client);
        compte.setPlafon(request.getPlafon());
        compte.setDebit(0);
        compte.setCredit(0);
        compte.setCompteId(save.getClientId());
        compteRepo.save(compte);
        return GestionClientMapper.INSTANCE.fromClient(save);
    }

    @Override
    public ClientDTO updateClient(ClientDTO clientDTO) throws GestionClientException {

        Client save = clientRepo.save(GestionClientMapper.INSTANCE.fromClientDTO(clientDTO));
        return GestionClientMapper.INSTANCE.fromClient(save);
    }

    @Override
    public void deleteClient(Long clientId) throws GestionServicesAutoException {
        Client client=clientRepo.findById(clientId).orElse(null);
        if(client==null)
            throw new GestionServicesAutoException(ERROR_TEXT_CLIENT);
        log.info("delete client:"+client.getClientId());
        clientRepo.deleteById(clientId);
    }

    @Override
    public ClientDTO getClient(Long clientId) throws GestionServicesAutoException {
        Client client=clientRepo.findById(clientId).orElse(null);
        if(client==null)
            throw new GestionServicesAutoException(ERROR_TEXT_CLIENT);
        return GestionClientMapper.INSTANCE.fromClient(client);
    }

    @Override
    public ClientPagination searchClient(int page, int size, String sortDirection, String sortBy, SearchClientRequest request) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Client> all = clientRepo.search(request,pageable);
        ClientPagination paginationDTO=new ClientPagination();
        paginationDTO.setContent(GestionClientMapper.INSTANCE.fromClient(all.getContent()));
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public List<ClientDTO> getListClient() {
        return GestionClientMapper.INSTANCE.fromClient(clientRepo.findAll());
    }


    @Override
    public void deleteAccount(Long accountId) throws GestionServicesAutoException {
        Compte compte = compteRepo.findById(accountId).orElse(null);
        if(compte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_COMPTE);
        compteRepo.deleteById(accountId);
    }
    @Override
    public CompteDTO saveAccount(Long clientId,double palfon) throws GestionServicesAutoException {
        Client client = clientRepo.findById(clientId).orElse(null);
        if(client==null)
            throw new GestionServicesAutoException(ERROR_TEXT_CLIENT);
        if (palfon<0)
            throw new GestionServicesAutoException(ERROR_TEXT_PLAFON_COMPTE);
        CompteDTO compteDTO=new CompteDTO();
        compteDTO.setCredit(0);
        compteDTO.setDebit(0);
        compteDTO.setPlafon(palfon);
        compteDTO.setClient(GestionClientMapper.INSTANCE.fromClient(client));
        Compte save = compteRepo.save(GestionClientMapper.INSTANCE.fromCompteDTO(compteDTO));
        return GestionClientMapper.INSTANCE.fromCompte(save);
    }

    @Override
    public CompteDTO updateAccount(CompteDTO compteDTO) {
        log.info("update compte:"+compteDTO.getCompteId());
        Compte save = compteRepo.save(GestionClientMapper.INSTANCE.fromCompteDTO(compteDTO));
        return GestionClientMapper.INSTANCE.fromCompte(save);
    }

    @Override
    public CompteDTO getAccount(Long compteId) throws GestionServicesAutoException {
        Compte compte=compteRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_COMPTE);
        return GestionClientMapper.INSTANCE.fromCompte(compte);
    }

    @Override
    public List<CompteDTO> getClientAccount(Long clientId) throws GestionServicesAutoException {
        Client client=clientRepo.findById(clientId).orElse(null);
        if(client==null)
            throw new GestionServicesAutoException(ERROR_TEXT_CLIENT);
        return GestionClientMapper.INSTANCE.fromCompte(compteRepo.findAllByClient_ClientId(clientId));
    }

    @Override
    public List<CompteDTO> getListAccounts() {
        return GestionClientMapper.INSTANCE.fromCompte(compteRepo.findAll());
    }



    @Override
    public OperationCompteDTO debit(Long compteId,
                                    Long employeId,
                                    double montant,
                                    String description,
                                    FromOperation fromWhat,
                                    TypePaiement typePaiement) throws GestionServicesAutoException {
        Employee employee = employeeRepo.findById(employeId).orElse(null);
        if(employee==null)
            throw new GestionServicesAutoException(ERROR_TEXT_EMPLOYE);

        Compte compte = compteRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_COMPTE);
        if((compte.getPlafon()-compte.getDebit())<montant)
            throw new GestionServicesAutoException(ERROR_TEXT_SOLDE_COMPTE);
        log.info("save debit operation");
        compte.setDebit(compte.getDebit()+montant);
        OperationCompte operationCompte=new OperationCompte();
        operationCompte.setDateOperation(new Date());
        operationCompte.setCompte(compte);
        operationCompte.setMontant(montant);
        operationCompte.setTypeOperation(typeOperationDC.DEBIT);
        operationCompte.setDescription(description);
        operationCompte.setIndexer(false);
        operationCompte.setFromWhat(fromWhat);
        operationCompte.setTypePaiement(typePaiement);
        operationCompte.setEmployee(employee);
        operationCompteRepo.save(operationCompte);
        compteRepo.save(compte);
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompte);

    }

    @Override
    public OperationCompteDTO credit(Long compteId,
                                     Long employeId,
                                     double montant,
                                     String description,
                                     FromOperation from_What,
                                     TypePaiement typePaiement) throws GestionServicesAutoException {
        Employee employee = employeeRepo.findById(employeId).orElse(null);
        if(employee==null)
            throw new GestionServicesAutoException(ERROR_TEXT_EMPLOYE);
        Compte compte = compteRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_COMPTE);
        log.info("save credit operation");
        compte.setCredit(compte.getCredit()+montant);
        OperationCompte operationCompte=new OperationCompte();
        operationCompte.setDateOperation(new Date());
        operationCompte.setCompte(compte);
        operationCompte.setMontant(montant);
        operationCompte.setTypeOperation(typeOperationDC.CREDIT);
        operationCompte.setDescription(description);
        operationCompte.setIndexer(false);
        operationCompte.setTypePaiement(typePaiement);
        operationCompte.setFromWhat(from_What);
        operationCompte.setEmployee(employee);
        operationCompteRepo.save(operationCompte);
        compteRepo.save(compte);
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompte);
    }

    @Override
    public List<OperationCompteDTO> getHistory(Long compteId) throws GestionServicesAutoException {
        Compte compte=compteRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_COMPTE);
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.findAllByCompte_CompteId(compteId));
    }

    @Override
    public List<OperationCompteDTO> findAllByDate(Date date)
    {
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.findAllByDateOperation(date));
    }

    @Override
    public List<OperationCompte> getAllByIndexer()
    {
        return operationCompteRepo.findAllByIndexer(false);
    }


    @Override
    public OperationCompteDTO setIndexer(Long id) throws GestionServicesAutoException {
        OperationCompte operationCompte = operationCompteRepo.findById(id).orElse(null);
        if(operationCompte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_OPERATION);
        operationCompte.setIndexer(!operationCompte.isIndexer());
        OperationCompte save = operationCompteRepo.save(operationCompte);
        return GestionClientMapper.INSTANCE.fromOperationCompte(save);
    }


    @Override
    public List<OperationCompteDTO> getAllDebitOperation(String type)
    {
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.findAllBytypeOperation(typeOperationDC.DEBIT.toString()));
    }

    @Override
    public List<OperationCompteDTO> getAllCreditOperation(String type)
    {
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.findAllBytypeOperation(typeOperationDC.CREDIT.toString()));
    }

    @Override
    public List<OperationCompteDTO> findAllOperationServiceByIndexerAndFromWhat(FromOperation fromOperation, boolean indexer)
    {
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.findAllByFromWhatAndIndexer(fromOperation, indexer));
    }

    @Override
    public List<OperationCompteDTO> findAllOperationCarburantByIndexerAndFromWhat(FromOperation fromOperation,boolean indexer)
    {
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.findAllByFromWhatAndIndexer(fromOperation,indexer));
    }


    @Override
    public List<OperationCompteDTO> getEtatCompteByIntervale(long compteId, Date d1, Date d2) throws GestionServicesAutoException {
        Compte compte = compteRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new GestionServicesAutoException(ERROR_TEXT_COMPTE);
        return GestionClientMapper.INSTANCE.fromOperationCompte(operationCompteRepo.getEtatClientByIntervale(d1, d2, compteId));
    }


    @Override
    public VoitureDTO getVoiture(long voitureId) throws GestionServicesAutoException {
        Voiture voiture = voitureRepo.findById(voitureId).orElse(null);
        if(voiture==null)
            throw new GestionServicesAutoException(ERROR_TEXT_VOITURE);
        return GestionClientMapper.INSTANCE.fromVoiture(voiture);
    }

    @Override
    public List<VoitureDTO> getAllVoiture()
    {
        return GestionClientMapper.INSTANCE.fromVoiture(voitureRepo.findAll());
    }

    @Override
    public VoiturePagination getAllVoitureByClient(int page, int size, String sortDirection, String sortBy,long clientId) throws GestionServicesAutoException {
        Client client = clientRepo.findById(clientId).orElse(null);
        if(client==null)
            throw new GestionServicesAutoException(ERROR_TEXT_CLIENT);
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Voiture> all = voitureRepo.findAllByClient_ClientId(clientId,pageable);
        VoiturePagination paginationDTO=new VoiturePagination();
        paginationDTO.setContent(GestionClientMapper.INSTANCE.fromVoiture(all.getContent()));
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
        //return GestionClientMapper.INSTANCE.fromVoiture(voitureRepo.findAllByClient_ClientId(clientId));
    }

    @Override
    public void deleteVoiture(long voitureId) throws GestionServicesAutoException {
        Voiture voiture = voitureRepo.findById(voitureId).orElse(null);
        if(voiture==null)
            throw new GestionServicesAutoException(ERROR_TEXT_VOITURE);
        voitureRepo.delete(voiture);
    }

    @Override
    public VoitureDTO saveVoiture(VoitureRequest voitureRequest) throws GestionServicesAutoException {
        Client client = clientRepo.findById(voitureRequest.getClientId()).orElse(null);
        if(client==null)
            throw new GestionServicesAutoException(ERROR_TEXT_CLIENT);
        Voiture voiture=new Voiture();
        voiture.setMatricule(voitureRequest.getMatricule());
        voiture.setNumeroChassis(voitureRequest.getNumeroChassis());
        voiture.setModel(voitureRequest.getModel());
        voiture.setMarque(voitureRequest.getMarque());
        voiture.setCategorieVoiture(voitureRequest.getCategorieVoiture());
        voiture.setCarburant(voitureRequest.getCarburant());
        voiture.setHybride(voitureRequest.isHybride());
        voiture.setNombreCylindre(voitureRequest.getNombreCylindre());
        voiture.setPuissanceFiscale(voitureRequest.getPuissanceFiscale());
        voiture.setContourKilometrage(voitureRequest.getContourKilometrage());
        voiture.setClient(client);
        Voiture save = voitureRepo.save(voiture);
        return GestionClientMapper.INSTANCE.fromVoiture(save);
    }

    @Override
    public VoitureDTO updateVoiture(Long voitureId,VoitureRequest request) throws GestionClientException {
        Client client = clientRepo.findById(request.getClientId()).orElseThrow(() -> new GestionClientException("client not found"));
        VoitureDTO voitureDTO=VoitureDTO.builder()
                .carburant(request.getCarburant())
                .categorieVoiture(request.getCategorieVoiture())
                .client(GestionClientMapper.INSTANCE.fromClient(client))
                .voitureId(voitureId)
                .model(request.getModel())
                .contourKilometrage(request.getContourKilometrage())
                .isHybride(request.isHybride())
                .marque(request.getMarque())
                .matricule(request.getMatricule())
                .nombreCylindre(request.getNombreCylindre())
                .numeroChassis(request.getNumeroChassis())
                .puissanceFiscale(request.getPuissanceFiscale())
                .build();
        Voiture save = voitureRepo.save(GestionClientMapper.INSTANCE.fromVoitureDTO(voitureDTO));
        return GestionClientMapper.INSTANCE.fromVoiture(save);
    }

    @Override
    public VoiturePagination searchVoiture(int page, int size, String sortDirection, String sortBy, SearchVoitureRequest request) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Voiture> all = voitureRepo.search(request,pageable);
        VoiturePagination paginationDTO=new VoiturePagination();
        paginationDTO.setContent(GestionClientMapper.INSTANCE.fromVoiture(all.getContent()));
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }
    //voiture
}
