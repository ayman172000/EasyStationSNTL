package org.arinfo.easystation.features.gestionServiceAuto.services;

import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.core.repository.EmployeeRepo;
import org.arinfo.easystation.features.core.repository.ProduitRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.SortiePompeRepo;
import org.arinfo.easystation.features.gestionClient.dto.DetailsDevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.DetailsFactureDTO;
import org.arinfo.easystation.features.gestionClient.dto.DevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.FactureDTO;
import org.arinfo.easystation.features.gestionClient.entities.*;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionClient.mapper.GestionClientMapper;
import org.arinfo.easystation.features.gestionClient.respository.*;
import org.arinfo.easystation.features.gestionClient.services.GestionClient;

import org.arinfo.easystation.features.gestionServiceAuto.dto.DetailsOperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperateurDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.LigneFactureCarburantRequest;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchDevisFactureRequest;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchOperationServiceRequest;
import org.arinfo.easystation.features.gestionServiceAuto.entities.DetailsOperationService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.Operateur;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.gestionServiceAuto.enums.EtatOperation;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.gestionServiceAuto.mapper.GestionServiceAutoMapper;
import org.arinfo.easystation.features.gestionServiceAuto.respository.DetailsOperationServiceRepo;
import org.arinfo.easystation.features.gestionServiceAuto.respository.OperationServiceRepo;
import org.arinfo.easystation.features.gestionServiceAuto.respository.VenteHuilePompisteRepo;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.features.hr.services.HRService;
import org.arinfo.easystation.features.inventaire.entities.Depot;
import org.arinfo.easystation.features.inventaire.entities.Stock;
import org.arinfo.easystation.features.inventaire.respository.DepotRepo;
import org.arinfo.easystation.features.inventaire.respository.StockRepo;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.arinfo.easystation.utils.ObjectPagination;
import org.arinfo.easystation.utils.services.ConverterChiffreToLettre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
@Transactional
public class GestionAutoServiceImpl implements GestionAutoService {

    private ConverterChiffreToLettre frenchNumberToWords;
    private DetailsOperationServiceRepo detailsOperationServiceRepo;
    private OperationServiceRepo operationServiceRepo;
    private VenteHuilePompisteRepo venteHuilePompisteRepo;
    private VoitureRepo voitureRepo;
    private SortiePompeRepo sortiePompeRepo;
    private HRService hrService;
    private ApplicationRepo applicationRepo;
    private EmployeeRepo employeeRepo;
    private ClientRepo clientRepo;
    private CompteRepo compteRepo;
    private DetailsDevisRepo detailsDevisRepo;
    private StockRepo stockRepo;
    private DepotRepo depotRepo;
    private DevisRepo devisRepo;
    private ProduitRepo produitRepo;
    private GestionClient gestionClient;
    private FactureRepo factureRepo;
    private DetailsFactureRepo detailsFactureRepo;
    private final String TEXT_ERROR_EMPLOYE = "Employe introuvables !!!";
    private final String TEXT_ERROR_VOITURE = "Voiture introuvables !!!";
    private final String TEXT_ERROR_CLIENT = "Client introuvables !!!";
    private final String TEXT_ERROR_DEPOT = "Depot introuvables !!!";
    private final String TEXT_ERROR_PRODUIT = "Produit introuvables !!!";
    private final String TEXT_ERROR_DEVIS = "Devis introuvables !!!";
    private final String TEXT_ERROR_FACTURE = "Facture introuvables !!!";
    private final String TEXT_ERROR_OPERATION_SERVICE = "Operation introuvables !!!";
    private final String TEXT_ERROR_COMPTE = "Compte introuvables !!!";

    @Override
    public OperateurDTO saveOperateur(OperateurDTO operateurDTO) throws HRException {
        Operateur save = employeeRepo.save(GestionServiceAutoMapper.INSTANCE.fromOperateurDTO(operateurDTO));
        hrService.saveAccountEmploye(save.getId());
        return GestionServiceAutoMapper.INSTANCE.fromOperateur(save);
    }

    @Override
    public OperateurDTO updateOperateur(OperateurDTO operateurDTO) {
        Operateur save = employeeRepo.save(GestionServiceAutoMapper.INSTANCE.fromOperateurDTO(operateurDTO));
        return GestionServiceAutoMapper.INSTANCE.fromOperateur(save);
    }

    @Override
    public void deleteOperateur(Long operateurId) throws GestionServicesAutoException {
        Employee employee = employeeRepo.findById(operateurId).orElse(null);
        if (employee == null)
            throw new GestionServicesAutoException(TEXT_ERROR_EMPLOYE);
        employeeRepo.deleteById(operateurId);
    }

    @Override
    public OperateurDTO getOperateur(Long operateurId) throws GestionServicesAutoException {
        Operateur employee = (Operateur) employeeRepo.findById(operateurId).orElse(null);
        if (employee == null)
            throw new GestionServicesAutoException(TEXT_ERROR_EMPLOYE);
        return GestionServiceAutoMapper.INSTANCE.fromOperateur(employee);
    }

    @Override
    public List<OperateurDTO> getAllOperateur() {
        List<OperateurDTO> collect = employeeRepo.findAll().stream().map(ope -> {
            if (ope instanceof Operateur) {
                return GestionServiceAutoMapper.INSTANCE.fromOperateur((Operateur) ope);
            } else
                return null;
        }).collect(Collectors.toList());
        collect.remove(null);
        return collect;
    }

    @Override
    public OperationServiceDTO initilialiserOperation(Long operateurId, Long ClientId, Long voitureId) throws GestionServicesAutoException {
        Voiture voiture = voitureRepo.findById(voitureId).orElse(null);
        if (voiture == null)
            throw new GestionServicesAutoException(TEXT_ERROR_VOITURE);
        Operateur employee = (Operateur) employeeRepo.findById(operateurId).orElse(null);
        if (employee == null)
            throw new GestionServicesAutoException(TEXT_ERROR_EMPLOYE);
        Client client = clientRepo.findById(ClientId).orElse(null);
        if (client == null)
            throw new GestionServicesAutoException(TEXT_ERROR_CLIENT);
        OperationService operationService = new OperationService();
        operationService.setOperateur(employee);
        operationService.setClient(client);
        operationService.setDate(new Date());
        operationService.setEtatOperation(EtatOperation.EN_COURS);
        operationService.setVoiture(voiture);
        OperationService save = operationServiceRepo.save(operationService);
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(save);
    }

    @Override
    public OperationServiceDTO getOperation(Long OpeartionId) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(OpeartionId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(operationService);
    }

    @Override
    public List<OperationServiceDTO> getAllOperations() {
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(operationServiceRepo.findAll());
    }

    @Override
    public void deleteOperation(Long operationId) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        this.detailsOperationServiceRepo.findAllByOperationService_OperationServiceId(operationId).stream().map(de -> {
            detailsOperationServiceRepo.deleteById(de.getDetailsOperationServiceId());
            return de;
        }).collect(Collectors.toList());
        operationServiceRepo.deleteById(operationId);
    }

    @Override
    public OperationServiceDTO updateOperation(OperationServiceDTO operationServiceDTO) {
        OperationService save = operationServiceRepo.save(GestionServiceAutoMapper.INSTANCE.fromOperationserviceDTO(operationServiceDTO));
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(save);
    }

    @Override
    public void cloturerOperation(Long operationId, TypePaiement typePaiement, Long CompteId) throws GestionServicesAutoException, GestionServicesAutoException, GestionClientException {
        Client client = compteRepo.getClientByCompteId(CompteId);
        OperationService operationService = operationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        Compte compte = compteRepo.findById(CompteId).orElse(null);
        if (compte == null)
            throw new GestionServicesAutoException(TEXT_ERROR_COMPTE);
        if (operationService.getEtatOperation().equals(EtatOperation.REGLER))
            throw new GestionServicesAutoException("operation already paid");
        double somme = 0;
        List<DetailsOperationService> detailsOperationService =
                detailsOperationServiceRepo.findAllByOperationService_OperationServiceId(operationId);
        for (DetailsOperationService d : detailsOperationService) {
            somme += ((d.getProduct().getPrix()) * d.getQuantite()) -
                    (
                            ((d.getProduct().getPrix()) * d.getQuantite())
                                    * d.getRemise()
                    );
        }
        operationService.setTotalApayer(somme);
        operationService.setEtatOperation(EtatOperation.REGLER);
        operationService.setIndexer(false);
        operationServiceRepo.save(operationService);
        String description = "reglement " + typePaiement + " d'operation N°" + operationId;
        if (typePaiement.equals(TypePaiement.ESPECES)) {
            gestionClient.credit(compte.getCompteId(), client.getClientId(), somme,
                    "versement du " + somme + " pour reglement d'operation N°" + operationId, FromOperation.From_Operation_Service, typePaiement);
            gestionClient.debit(compte.getCompteId(), client.getClientId(), somme, description, FromOperation.From_Operation_Service, typePaiement);
        } else if (typePaiement.equals(TypePaiement.CARTE_GICHET)) {
            gestionClient.credit(compte.getCompteId(), client.getClientId(), somme,
                    "versement du " + somme + " par carte guichet pour reglement d'operation N°" + operationId, FromOperation.From_Operation_Service, typePaiement);
            gestionClient.debit(compte.getCompteId(), client.getClientId(), somme, description, FromOperation.From_Operation_Service, typePaiement);
        } else if (typePaiement.equals(TypePaiement.CHEQUE)) {
            gestionClient.credit(compte.getCompteId(), client.getClientId(), somme,
                    "versement du " + somme + " par CHEQUE pour reglement d'operation N°" + operationId, FromOperation.From_Operation_Service, typePaiement);
            gestionClient.debit(compte.getCompteId(), client.getClientId(), somme, description, FromOperation.From_Operation_Service, typePaiement);
        } else if (typePaiement.equals(TypePaiement.VIGNETTE)) {
            gestionClient.credit(compte.getCompteId(), client.getClientId(), somme,
                    "versement du " + somme + " par Vingnette pour reglement d'operation N° " + operationId, FromOperation.From_Operation_Service, typePaiement);
            gestionClient.debit(compte.getCompteId(), client.getClientId(), somme, description, FromOperation.From_Operation_Service,
                    typePaiement);
        } else if (typePaiement.equals(TypePaiement.CARTE_FIDELITE)) {
            gestionClient.credit(compte.getCompteId(), client.getClientId(), somme,
                    "versement du " + somme + " par carte de fidelite pour reglement d'operation N° " + operationId, FromOperation.From_Operation_Service, typePaiement);
            gestionClient.debit(compte.getCompteId(),
                    client.getClientId(),
                    somme,
                    description,
                    FromOperation.From_Operation_Service,
                    typePaiement);
        } else if (typePaiement.equals(TypePaiement.CLIENT_EN_COMPTE)) {
            gestionClient.debit(compte.getCompteId(),
                    client.getClientId(),
                    somme,
                    description,
                    FromOperation.From_Operation_Service,
                    typePaiement);
        }
        FactureDTO factureDTO = saveFactureOperationService(operationId);


    }

    @Override
    public List<OperationServiceDTO> getAllByDate(Date date) {
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(operationServiceRepo.findAllByDate(date));
    }

    @Override
    public ObjectPagination<OperationServiceDTO> getAllOperationByVoiture(long voitureId,int page,int size,String sortDirection,String sortBy) throws GestionServicesAutoException {
        Voiture voiture = voitureRepo.findById(voitureId).orElse(null);
        if (voiture == null)
            throw new GestionServicesAutoException(TEXT_ERROR_VOITURE);
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection), sortBy));
        Pageable pageable = PageRequest.of(page, size, Sort.by(sorts));
        Page<OperationService> all = operationServiceRepo.findAllByVoitureVoitureId(voitureId,pageable);
        ObjectPagination<OperationServiceDTO> paginationDTO = new ObjectPagination<>();
        paginationDTO.setContent(GestionServiceAutoMapper.INSTANCE.fromOperationService(all.getContent()));
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if (page == 0) {
            paginationDTO.setFirst(true);
        } else if (page == (all.getTotalPages() - 1)) {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public List<DetailsOperationServiceDTO> getDetailsOperationService(Long operationId) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        List<DetailsOperationService> all = detailsOperationServiceRepo.findAllByOperation(operationId);
        return GestionServiceAutoMapper.INSTANCE.fromDetailOperationservice(all);
    }

    @Override
    public DetailsOperationServiceDTO insertLigneService(Long operationId, Long productId, Long qte, float remise, Long depotId) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        Product product = produitRepo.findById(productId).orElse(null);
        if (product == null)
            throw new GestionServicesAutoException(TEXT_ERROR_PRODUIT);
        Depot depot = depotRepo.findById(depotId).orElse(null);
        if (depot == null)
            throw new GestionServicesAutoException(TEXT_ERROR_DEPOT);
        DetailsOperationService detailsOperationService = new DetailsOperationService();
        detailsOperationService.setOperationService(operationService);
        detailsOperationService.setProduct(product);
        detailsOperationService.setQuantite(Math.toIntExact(qte));
        detailsOperationService.setRemise(remise);
        int d = 0;
        for (Stock s : product.getStocks()) {
            if (s.getDepot().getDepotId() == depotId) {
                if (s.getQuantite() >= qte) {
                    s.setQuantite(s.getQuantite() - qte);
                    stockRepo.save(s);
                    d = 1;
                }
            }
        }
        if (d == 0)
            throw new GestionServicesAutoException("produit en repture");
        DetailsOperationService save = detailsOperationServiceRepo.save(detailsOperationService);
        return GestionServiceAutoMapper.INSTANCE.fromDetailOperationservice(save);
    }

    @Override
    public DetailsOperationServiceDTO insertServiceToLigneService(Long operationId, Long productId, Long qte, float remise) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        Product product = produitRepo.findById(productId).orElse(null);
        if (product == null)
            throw new GestionServicesAutoException(("Service not found"));
        DetailsOperationService detailsOperationService = new DetailsOperationService();
        detailsOperationService.setOperationService(operationService);
        detailsOperationService.setProduct(product);
        detailsOperationService.setQuantite(Math.toIntExact(qte));
        detailsOperationService.setRemise(remise);
        DetailsOperationService save = detailsOperationServiceRepo.save(detailsOperationService);
        return GestionServiceAutoMapper.INSTANCE.fromDetailOperationservice(save);
    }

    @Override
    public void deleteServiceFromLigneService(Long operationId) throws GestionServicesAutoException {
        DetailsOperationService operationService = detailsOperationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        detailsOperationServiceRepo.deleteById(operationId);
    }

    @Override
    public void deleteLigneService(Long operationId, Long productId, Long qte, Long depotId) throws GestionServicesAutoException {
        DetailsOperationService operationService = detailsOperationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        Product product = produitRepo.findById(productId).orElse(null);
        if (product == null)
            throw new GestionServicesAutoException((TEXT_ERROR_PRODUIT));
        Depot depot = depotRepo.findById(depotId).orElse(null);
        if (depot == null)
            throw new GestionServicesAutoException(TEXT_ERROR_DEPOT);

        int d = 0;
        for (Stock s : product.getStocks()) {
            if (s.getDepot().getDepotId() == depotId) {
                s.setQuantite(s.getQuantite() + qte);
                stockRepo.save(s);
                d = 1;
            } else {
                Stock stock = new Stock();
                stock.setProduct(product);
                stock.setDepot(depot);
                stock.setQuantite(qte);
                stockRepo.save(stock);
            }
        }
        detailsOperationServiceRepo.deleteById(operationId);
    }


    @Override
    public DetailsOperationServiceDTO updateLigneService(DetailsOperationServiceDTO detailsOperationServiceDTO) {
        DetailsOperationService save = detailsOperationServiceRepo.save(GestionServiceAutoMapper.INSTANCE.fromDetailOperationserviceDTO(detailsOperationServiceDTO));
        double somme = 0;
        for (DetailsOperationService dos : save.getOperationService().getOperationServiceList()) {
            somme += dos.getQuantite() * dos.getProduct().getPrix();
        }
        save.getOperationService().setTotalApayer(somme);
        operationServiceRepo.save(save.getOperationService());
        return GestionServiceAutoMapper.INSTANCE.fromDetailOperationservice(save);
    }


    @Override
    public List<OperationServiceDTO> getAllBuIndexer() {
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(operationServiceRepo.findAllByIndexer(false));
    }

    @Override
    public OperationServiceDTO setIndexer(Long id) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(id).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        operationService.setIndexer(!operationService.isIndexer());
        OperationService save = operationServiceRepo.save(operationService);
        return GestionServiceAutoMapper.INSTANCE.fromOperationService(save);
    }


    //devis
    @Override
    public ObjectPagination<DevisDTO> getAllDevis(int page,int size,String sortBy,String sortDirection,SearchDevisFactureRequest request) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Devis> all = devisRepo.search(pageable,request);
        ObjectPagination<DevisDTO> paginationDTO=new ObjectPagination<>();
        paginationDTO.setContent(GestionClientMapper.INSTANCE.fromDevis((all.getContent())));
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
    public List<DetailsDevisDTO> getDetailsDevis(long devisId) throws GestionServicesAutoException {
        Devis devis = devisRepo.findById(devisId).orElse(null);
        if (devis == null)
            throw new GestionServicesAutoException(TEXT_ERROR_DEVIS);
        List<DetailsDevis> all = detailsDevisRepo.getDetailsDevis(devisId);
        return GestionClientMapper.INSTANCE.fromDetailDevis((all));
    }

    @Override
    public DevisDTO saveDevis(Long clientId) throws GestionServicesAutoException {
        Client client = clientRepo.findById(clientId).orElse(null);
        if (client == null)
            throw new GestionServicesAutoException(TEXT_ERROR_CLIENT);
        Devis devis = new Devis();
        devis.setClient(client);
        devis.setDate(new Date());
        devis.setTotalApayer(0);
        devis.setTotalApayerEnLettre(frenchNumberToWords.convert(0));
        Devis save = devisRepo.save(devis);
        return GestionClientMapper.INSTANCE.fromDevis(save);
    }

    @Override
    public DetailsDevisDTO insertLigneToDevis(Long devisId, Long productId, int qte, float remise) throws GestionServicesAutoException {
        Devis devis = devisRepo.findById(devisId).orElse(null);
        if (devis == null)
            throw new GestionServicesAutoException(TEXT_ERROR_DEVIS);
        Product product = produitRepo.findById(productId).orElse(null);
        if (product == null)
            throw new GestionServicesAutoException(TEXT_ERROR_PRODUIT);
        DetailsDevis detailsDevis = new DetailsDevis();
        detailsDevis.setDevis(devis);
        detailsDevis.setProduct(product);
        detailsDevis.setQuantite(qte);
        detailsDevis.setRemise(remise);
        if (remise > 0) {
            double montantRemise = (product.getPrix() * remise);
            devis.setTotalApayer(devis.getTotalApayer() +
                    (
                            (product.getPrix() * qte)) - montantRemise * qte
            );
        } else {
            devis.setTotalApayer(devis.getTotalApayer() + (product.getPrix() * qte));
        }
        devis.setTotalApayerEnLettre(
                frenchNumberToWords.convert(devis.getTotalApayer()));
        DetailsDevis save = detailsDevisRepo.save(detailsDevis);
        devisRepo.save(devis);
        return GestionClientMapper.INSTANCE.fromDetailDevis(save);
    }

    @Override
    public DetailsDevisDTO updateLigneDevis(DetailsDevisDTO detailsDevisDTO) {
        DetailsDevis save = detailsDevisRepo.save(GestionClientMapper.INSTANCE.fromDetailDevisDTO(detailsDevisDTO));
        double somme = 0;
        for (DetailsDevis dtd : save.getDevis().getDetailsDevis()) {
            somme += dtd.getProduct().getPrix() * dtd.getQuantite();
        }
        save.getDevis().setTotalApayer(somme);
        save.getDevis().setTotalApayerEnLettre(frenchNumberToWords.convert(somme));
        devisRepo.save(save.getDevis());
        return GestionClientMapper.INSTANCE.fromDetailDevis(save);
    }

    @Override
    public void deleteLigneDevis(Long ligneId) throws GestionServicesAutoException {
        DetailsDevis detailsDevis = detailsDevisRepo.findById(ligneId).orElse(null);
        if (detailsDevis == null)
            throw new GestionServicesAutoException("ligne devis not found");
        detailsDevis.getDevis().setTotalApayer(
                detailsDevis.getDevis().getTotalApayer() - (
                        detailsDevis.getQuantite() * detailsDevis.getProduct().getPrix()));
        detailsDevis.getDevis().setTotalApayerEnLettre(frenchNumberToWords.convert(
                detailsDevis.getDevis().getTotalApayer()
        ));
        devisRepo.save(detailsDevis.getDevis());
        detailsDevisRepo.deleteById(ligneId);
    }


    @Override
    public DevisDTO getDevis(Long devisId) throws GestionServicesAutoException {
        Devis devis = devisRepo.findById(devisId).orElse(null);
        if (devis == null)
            throw new GestionServicesAutoException("devis not found ");
        return GestionClientMapper.INSTANCE.fromDevis(devis);
    }

    @Override
    public void deleteDevis(Long id) throws GestionServicesAutoException {
        Devis devis = devisRepo.findById(id).orElse(null);
        if (devis == null) {
            throw new GestionServicesAutoException(TEXT_ERROR_DEVIS);
        }
        devisRepo.deleteById(id);
    }
    //devis

    //factures
    @Override
    public ObjectPagination<FactureDTO> getAllFacture(int page, int size, String sortBy, String sortDirection, SearchDevisFactureRequest request) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Facture> all = factureRepo.search(pageable,request);
        ObjectPagination<FactureDTO> paginationDTO=new ObjectPagination<>();
        paginationDTO.setContent(GestionClientMapper.INSTANCE.fromFacture(all.getContent()));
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
    public FactureDTO getFacture(Long id) throws GestionServicesAutoException {
        Facture facture = factureRepo.findById(id).orElse(null);
        if (facture == null)
            throw new GestionServicesAutoException("facture not found");
        return GestionClientMapper.INSTANCE.fromFacture(facture);
    }

    @Override
    public List<DetailsFactureDTO> getDetailsFacture(Long factureId) throws GestionServicesAutoException {
        factureRepo.findById(factureId).orElseThrow(()->new GestionServicesAutoException("facture not found"));

        List<DetailsFacture> all = detailsFactureRepo.getDetailsFacture(factureId);
         return  GestionClientMapper.INSTANCE.fromDetailsFacture(all);
    }

    @Override
    public Facture saveFct(Facture facture) {
        return factureRepo.save(facture);
    }

    @Override
    public FactureDTO saveFactureOperationService(Long operationId) throws GestionServicesAutoException {
        OperationService operationService = operationServiceRepo.findById(operationId).orElse(null);
        if (operationService == null)
            throw new GestionServicesAutoException(TEXT_ERROR_OPERATION_SERVICE);
        if (operationService.isFactured())
            throw new GestionServicesAutoException("operation already factured");
        Facture facture = new Facture();
        facture.setDate(new Date());
        facture.setOperationService(operationService);
        facture.setClient(operationService.getClient());
        facture.getOperationService().setFactured(true);
        facture.setTypeFacture("SERVICE");
        facture.setTauxTVA(applicationRepo.getTauxTVAService().orElse(0.0));
        facture = this.saveFct(facture);
        double some = 0;
        List<DetailsOperationServiceDTO> detailsOperationServiceDTOS = GestionServiceAutoMapper.INSTANCE.fromDetailOperationservice(this.detailsOperationServiceRepo.findAllByOperationService_OperationServiceId(operationId));
        for (DetailsOperationServiceDTO data : detailsOperationServiceDTOS) {
            DetailsOperationService detailsOperationService = GestionServiceAutoMapper.INSTANCE.fromDetailOperationserviceDTO(data);
            DetailsFacture detailsFacture = new DetailsFacture();
            detailsFacture.setFacture(facture);
            detailsFacture.setProduct(detailsOperationService.getProduct());
            detailsFacture.setQuantite(detailsOperationService.getQuantite());
            detailsFactureRepo.save(detailsFacture);
            some += detailsOperationService.getQuantite() * detailsOperationService.getProduct().getPrix();
        }
        facture.setTotal(some);
        facture.setTotalEnLettre(frenchNumberToWords.convert(some));
        operationService.setFactured(true);
        operationServiceRepo.save(operationService);
        Facture save = factureRepo.save(facture);
        return GestionClientMapper.INSTANCE.fromFacture(save);
    }

    @Override
    public FactureDTO initialFactureCarburant(Long clientId) throws GestionServicesAutoException {
        Client client = clientRepo.findById(clientId).orElse(null);
        if (client == null)
            throw new GestionServicesAutoException(TEXT_ERROR_CLIENT);
        Facture facture = new Facture();
        facture.setClient(client);
        facture.setDate(new Date());
        facture.setTypeFacture("CARBURANT");
        facture.setTauxTVA(applicationRepo.getTauxTVACarburant().orElse(0.1));
        Facture save = factureRepo.save(facture);
        return GestionClientMapper.INSTANCE.fromFacture(save);
    }

    @Override
    public FactureDTO saveFactureCarburant(LigneFactureCarburantRequest request) throws GestionServicesAutoException {
        double totalVente = sortiePompeRepo.getTotalVente();
        double totalTVA = factureRepo.getTotalFactureCarburant();
        Facture facture = factureRepo.findById(request.getFactureId()).orElse(null);
        if (facture == null)
            throw new GestionServicesAutoException(TEXT_ERROR_FACTURE);
        Product product = produitRepo.findById(request.getCarburantId()).orElse(null);
        if (product == null)
            throw new GestionServicesAutoException("carburant not found");
        if ((totalVente - totalTVA) < request.getQte() * product.getPrix())
            throw new GestionServicesAutoException("vous avez depassez le montant de carburant vendu");
        DetailsFacture detailsFacture = new DetailsFacture();
        detailsFacture.setFacture(facture);
        detailsFacture.setProduct(product);
        detailsFacture.setQuantite(request.getQte());
        if (request.getRemise() > 0) {
            detailsFacture.setRemise(request.getRemise());
            double montantRemise = (product.getPrix() * request.getRemise());
            facture.setTotal(facture.getTotal() +
                    (
                            (product.getPrix() * request.getQte())) - montantRemise * request.getQte()
            );
        } else {
            detailsFacture.setRemise(0);
            facture.setTotal(facture.getTotal() + (product.getPrix() * request.getQte()));
        }
        detailsFactureRepo.save(detailsFacture);

        facture.setTotalEnLettre(frenchNumberToWords.convert(facture.getTotal()));
        Facture save = factureRepo.save(facture);
        return GestionClientMapper.INSTANCE.fromFacture(save);
    }

    @Override
    public double getTotalFactureByPeriode(Date d1, Date d2) {
        double total = 0;
        if (factureRepo.getTotalFacture(d1, d2) > 0)
            total = factureRepo.getTotalFacture(d1, d2);
        return total;
    }

    @Override
    public List<DetailsFactureDTO> getDetailsFactureByOperation(Long operationId) {
        return GestionClientMapper.INSTANCE.fromDetailsFacture(detailsFactureRepo.getDetailsFactureByOperation(operationId));
    }

    @Override
    public FactureDTO getFactureByOperation(Long operationId) throws GestionServicesAutoException {
        Facture factureByOperation = factureRepo.findFactureByOperation(operationId);
        if (factureByOperation == null)
            throw new GestionServicesAutoException(TEXT_ERROR_FACTURE);
        return GestionClientMapper.INSTANCE.fromFacture(factureByOperation);

    }

    @Override
    public ObjectPagination<OperationServiceDTO> searchOperations(int page, int size, String sortDirection, String sortBy, SearchOperationServiceRequest request) {
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection), sortBy));
        Pageable pageable = PageRequest.of(page, size, Sort.by(sorts));
        Page<OperationService> all = operationServiceRepo.search(pageable,request);
        ObjectPagination<OperationServiceDTO> paginationDTO = new ObjectPagination<>();
        paginationDTO.setContent(GestionServiceAutoMapper.INSTANCE.fromOperationService(all.getContent()));
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if (page == 0) {
            paginationDTO.setFirst(true);
        } else if (page == (all.getTotalPages())) {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }
}
