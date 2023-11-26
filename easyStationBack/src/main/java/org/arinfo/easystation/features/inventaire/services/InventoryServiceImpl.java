package org.arinfo.easystation.features.inventaire.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.dto.ProductPagination;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.core.mapper.CoreMapper;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.core.repository.ProduitRepo;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.VenteCarburantDirectDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchVenteDirectRequest;
import org.arinfo.easystation.features.gestionCarburant.entities.Carburant;
import org.arinfo.easystation.features.gestionCarburant.entities.Reservoir;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.arinfo.easystation.features.gestionCarburant.repository.ReservoirRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.VenteCarburantDirectRepo;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.Compte;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionClient.respository.ClientRepo;
import org.arinfo.easystation.features.gestionClient.respository.CompteRepo;
import org.arinfo.easystation.features.gestionClient.services.GestionClient;
import org.arinfo.easystation.features.gestionServiceAuto.dto.HuileDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.LavageServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.PieceRechangeDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.Huile;
import org.arinfo.easystation.features.gestionServiceAuto.entities.LavageService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.PieceRechange;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.gestionServiceAuto.mapper.GestionServiceAutoMapper;
import org.arinfo.easystation.features.inventaire.dto.*;
import org.arinfo.easystation.features.inventaire.dto.request.*;
import org.arinfo.easystation.features.inventaire.dto.response.FournisseurPaginationDTO;
import org.arinfo.easystation.features.inventaire.dto.response.OperationFournisseurResponse;
import org.arinfo.easystation.features.inventaire.dto.response.StockPagination;
import org.arinfo.easystation.features.inventaire.dto.response.StockResponse;
import org.arinfo.easystation.features.inventaire.entities.*;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;
import org.arinfo.easystation.features.inventaire.exceptions.InventaireException;
import org.arinfo.easystation.features.inventaire.mapper.InventoryMapper;
import org.arinfo.easystation.features.inventaire.respository.*;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.arinfo.easystation.utils.ObjectPagination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class InventoryServiceImpl implements InventoryService {
    private DepotRepo depotRepo;
    private StockRepo stockRepo;
    private ProduitRepo produitRepo;
    private FournisseurRepo fournisseurRepo;
    private CommandeRepo commandeRepo;
    private LigneCommandeRepo ligneCommandeRepo;
    private ReservoirRepo reservoirRepo;
    private CompteRepo compteRepo;
    private GestionClient serviceClient;
    private VenteCarburantDirectRepo venteCarburantDirectRepo;
    private ApplicationRepo applicationRepo;
    private OperationFournisseurRepo operationFournisseurRepo;
    private final String TEXT_ERROR_FOURNISSEUR="fournisseur introuvable !!!";
    @Override
    public FournisseurDTO saveFournisseur(FournisseurDTO fournisseurDTO) {
        return InventoryMapper.INSTANCE.INSTANCE.fromFournisseurToFournisseurDto(
                fournisseurRepo.save(InventoryMapper.INSTANCE.INSTANCE.fromFournisseurDtoToFournisseur(fournisseurDTO))
        );
    }

    @Override
    public FournisseurDTO updateFournisseur(FournisseurDTO fournisseurDTO) throws InventaireException {
        log.info("update  fournisseur ("+fournisseurDTO.getNomComplet()+")");
        Optional<Fournisseur> fournisseur = fournisseurRepo.findById(fournisseurDTO.getFournisseurId());
        if(fournisseur.isPresent())
        {
            return InventoryMapper.INSTANCE.INSTANCE.fromFournisseurToFournisseurDto(
                    fournisseurRepo.save(InventoryMapper.INSTANCE.INSTANCE.fromFournisseurDtoToFournisseur(fournisseurDTO)));
        }
        else
        {
            throw new InventaireException(TEXT_ERROR_FOURNISSEUR);
        }
    }

    @Override
    public FournisseurDTO getFournisseur(Long fournisseurId) throws InventaireException {
        Fournisseur fournisseur=fournisseurRepo.findById(fournisseurId).orElse(null);
        if(fournisseur==null)
            throw new InventaireException(TEXT_ERROR_FOURNISSEUR);
        return InventoryMapper.INSTANCE.INSTANCE.fromFournisseurToFournisseurDto(fournisseur);
    }

    @Override
    public FournisseurPaginationDTO getAllFournisseurs(int page, int size, String sortDirection, String sortBy, SearchFournisseurDTO searchFournisseurDTO) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.DESC,sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Fournisseur> allFournisseur = fournisseurRepo.findAll(pageable);
       FournisseurPaginationDTO paginationDTO=new FournisseurPaginationDTO();
        paginationDTO.setContent(InventoryMapper.INSTANCE.fromFournisseurToFournisseurDto(allFournisseur.getContent()));
        paginationDTO.setNumber(allFournisseur.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(allFournisseur.getTotalPages());
        paginationDTO.setTotalElements(allFournisseur.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (allFournisseur.getTotalPages()-1))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public List<FournisseurDTO> getAllFournisseurs() {
        return InventoryMapper.INSTANCE.fromFournisseurToFournisseurDto(fournisseurRepo.findAll());
    }

    @Override
    public void deleteFournisseur(Long fournisseurId) throws InventaireException {
        Fournisseur fournisseur=fournisseurRepo.findById(fournisseurId).orElse(null);
        if(fournisseur==null)
            throw new InventaireException(TEXT_ERROR_FOURNISSEUR);
        log.info("delete fournisseur ("+fournisseur.getNomComplet()+")");
        fournisseurRepo.deleteById(fournisseurId);
    }

    @Override
    public DepotDTO saveDepot(DepotDTO depotDTO) {
        log.info("save new depot");
        Depot save = depotRepo.save(InventoryMapper.INSTANCE.INSTANCE.fromDepotDTO(depotDTO));
        return InventoryMapper.INSTANCE.INSTANCE.fromDepot(save);
    }

    @Override
    public DepotDTO updateDepot(DepotDTO depotDTO) {
        log.info("update depot("+depotDTO.toString()+")");
        Depot save = depotRepo.save(InventoryMapper.INSTANCE.INSTANCE.fromDepotDTO(depotDTO));
        return InventoryMapper.INSTANCE.INSTANCE.fromDepot( save);
    }

    @Override
    public DepotDTO getDepot(Long depotId) throws InventaireException {
        Depot depot=depotRepo.findById(depotId).orElse(null);
        if(depot==null)
            throw new InventaireException("depot Not Found");
        return InventoryMapper.INSTANCE.fromDepot(depot);
    }

    @Override
    public void deleteDepot(Long depotId) throws InventaireException {
        Depot depot=depotRepo.findById(depotId).orElse(null);
        if(depot==null)
            throw new InventaireException("depot Not Found");
        depotRepo.deleteById(depotId);
    }

    @Override
    public List<DepotDTO> getListDepot() {
        return InventoryMapper.INSTANCE.fromDepot(depotRepo.findAll());
    }

    @Override
    public void productToDepot(long depotId, long productId, long qte) throws InventaireException {
        Depot depot=depotRepo.findById(depotId).orElse(null);
        if(depot==null)
            throw new InventaireException("depot Not Found");
        Product product=produitRepo.findById(productId).orElse(null);
        if(product==null)
            throw new InventaireException("product Not Found");
        Stock stock=new Stock();
        stock.setProduct(product);
        stock.setDepot( depot);
        stock.setQuantite(qte);
        stockRepo.save(stock);
    }

    @Override
    public List<ProductDTO> getProductInRepture() {

        return null;
    }

    @Override
    public void saveHuile(PieceRequest request) throws InventaireException {
        log.info("save new huile");
        Fournisseur fournisseur=fournisseurRepo.findById(request.getFournisseurId()).orElse(null);
        if(fournisseur==null)
            throw new InventaireException("fournisseur not fund");
        Huile huile= new Huile();
        huile.setTypeHuil("type");
        huile.setNom(request.getNom());
        huile.setCout(request.getCout());
        huile.setService(false);
        huile.setPrix(request.getPrix());
        huile.setRef(request.getRef());
        produitRepo.save(huile);
    }

    @Override
    public HuileDTO updateHuile(HuileDTO huileDTO) {
        log.info("update huile ("+huileDTO.toString()+")");
        Huile save = produitRepo.save(GestionServiceAutoMapper.INSTANCE.fromHuileDTO(huileDTO));
        return GestionServiceAutoMapper.INSTANCE.fromhuile(save);
    }

    @Override
    public void deleteHuile(Long huileId) throws InventaireException {
        Product product = produitRepo.findById(huileId).orElse(null);
        if(product==null)
            throw new InventaireException("huile not found");
        produitRepo.deleteById(huileId);
    }

    @Override
    public void savePiece(PieceRequest request) throws InventaireException {
        log.info("save new PieceRechange");
        Fournisseur fournisseur=fournisseurRepo.findById(request.getFournisseurId()).orElse(null);
        if(fournisseur==null)
            throw new InventaireException("fournisseur not fund");
        PieceRechange pieceRechange= new PieceRechange();
        pieceRechange.setTypePiece("type");
        pieceRechange.setNom(request.getNom());
        pieceRechange.setCout(request.getCout());
        pieceRechange.setService(false);
        pieceRechange.setPrix(request.getPrix());
        pieceRechange.setRef(request.getRef());
        produitRepo.save(pieceRechange);
        //return (PieceRechangeDTO) CoreMapper.INSTANCE.fromProduct(pieceRechange);
    }

    @Override
    public PieceRechangeDTO updatePiece(PieceRechangeDTO pieceRechangeDTO) {
        log.info("update piece ("+pieceRechangeDTO.toString()+")");
        PieceRechange save = produitRepo.save(GestionServiceAutoMapper.INSTANCE.fromPieceDTO(pieceRechangeDTO));
        return GestionServiceAutoMapper.INSTANCE.fromPiece(save);
    }

    @Override
    public void deletePiece(Long pieceId) throws InventaireException {
        Product product = produitRepo.findById(pieceId).orElse(null);
        if(product==null)
            throw new InventaireException("piece not found");
        produitRepo.deleteById(pieceId);
    }

    @Override
    public LavageServiceDTO saveService(LavageServiceDTO lavageServiceDTO) {
        log.info("save new lavage/service");
        lavageServiceDTO.setService(true);
        LavageService save = produitRepo.save(GestionServiceAutoMapper.INSTANCE.fromLavageDTO(lavageServiceDTO));
        return GestionServiceAutoMapper.INSTANCE.fromLavage(save);
    }

    @Override
    public LavageServiceDTO updateServic(LavageServiceDTO lavageServiceDTO) {
        log.info("update lavage/service ("+lavageServiceDTO.getNom()+")");
        lavageServiceDTO.setService(true);
        LavageService save = produitRepo.save(GestionServiceAutoMapper.INSTANCE.fromLavageDTO(lavageServiceDTO));
        return GestionServiceAutoMapper.INSTANCE.fromLavage(save);
    }

    @Override
    public void deleteService(Long serviceId) throws InventaireException {
        Product product = produitRepo.findById(serviceId).orElse(null);
        if(product==null)
            throw new InventaireException("service not found");
        produitRepo.deleteById(serviceId);
    }

    @Override
    public CommandeDTO saveCommande(Long fournisseurId, TypeCommande typeCommande,String refCommande) throws InventaireException {
        Fournisseur fournisseur=fournisseurRepo.findById(fournisseurId).orElse(null);
        if(fournisseur==null)
            throw new InventaireException("fournisseur not fund");
        Commande commande=new Commande();
        commande.setEtatCommande(EtatCommande.EN_COURS);
        commande.setFournisseur(fournisseur);
        commande.setDateCommande(new Date());
        commande.setTypeCommande(typeCommande);
        commande.setRefCommande(refCommande);
        Commande save = commandeRepo.save(commande);
        return InventoryMapper.INSTANCE.fromCommande(save);
    }

    @Override
    public void deleteCommande(Long commandeId) throws InventaireException {
        Commande commande = commandeRepo.findById(commandeId).orElse(null);
        if(commande==null)
            throw new InventaireException("commande not found");
        commandeRepo.deleteById(commandeId);
    }

    @Override
    public ObjectPagination<CommandeDTO> getAllCmdByFournisseur(Long fournisseurId,int page,int size,String sortDirection,String sortBy) throws InventaireException {
        Fournisseur fournisseur = fournisseurRepo.findById(fournisseurId).orElse(null);
        if(fournisseur==null)
            throw new InventaireException("fournisseur Not Found");
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection), sortBy));
        Pageable pageable = PageRequest.of(page, size, Sort.by(sorts));
        Page<Commande> all = commandeRepo.findAllByFournisseur_FournisseurId(fournisseurId,pageable);
        ObjectPagination<CommandeDTO> paginationDTO = new ObjectPagination<>();
        paginationDTO.setContent(InventoryMapper.INSTANCE.fromCommande(all.getContent()));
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
    public LigneCommandeDTO saveLigneCommande(long commandeId, long productId, Long qte) throws InventaireException {
        Commande commande=commandeRepo.findById(commandeId).orElse(null);
        if(commande==null)
            throw new InventaireException("Commande not found");
        Product product=produitRepo.findById(productId).orElse(null);
        if(product==null)
            throw  new InventaireException("product not found");
        for(LigneCommande l:commande.getLigneCommandes())
        {
            if(l.getProduct().getIdProduit()==productId)
            {
                l.setQuantiteDemande(l.getQuantiteDemande()+qte);
                //l.setQuantiteDepoter(0L);
                //l.setQuantiteVenduDirectement(0L);
                LigneCommande save = ligneCommandeRepo.save(l);
                return InventoryMapper.INSTANCE.fromLigneCommande(save);
            }
        }
        LigneCommande ligneCommande=new LigneCommande();
        ligneCommande.setCommande(commande);
        ligneCommande.setProduct(product);
        ligneCommande.setQuantiteDemande(qte);
        ligneCommande.setQuantiteRecu(0L);
        ligneCommande.setQuantiteDepoter(0L);
        ligneCommande.setQuantiteVenduDirectement(0L);
        LigneCommande save = ligneCommandeRepo.save(ligneCommande);
        return InventoryMapper.INSTANCE.fromLigneCommande(save);
    }

    @Override
    public void deleteLingneCommande(Long ligneId) throws InventaireException {
        LigneCommande ligneCommande=ligneCommandeRepo.findById(ligneId).orElse(null);
        if(ligneCommande==null)
            throw new InventaireException("Ligne cmd not found");
        if(ligneCommande.isLoocked())
            throw new InventaireException("Cannot delete line");
        ligneCommandeRepo.deleteById(ligneId);
    }

    @Override
    public LigneCommandeDTO updateLigne(LigneCommandeDTO ligneCommandeDTO) throws InventaireException {
        Optional<LigneCommande> ligne = ligneCommandeRepo.findById(ligneCommandeDTO.getId());
        if(ligne.isPresent())
        {
            LigneCommande save = ligneCommandeRepo.save(InventoryMapper.INSTANCE.fromLigneCommandeDTO(ligneCommandeDTO));
            return InventoryMapper.INSTANCE.fromLigneCommande(save);
        }
        else
        {
            throw new InventaireException("ligne commane not found");
        }
    }

    @Override
    public CommandeDTO updateCommande(CommandeDTO commandeDTO) {
        return InventoryMapper.INSTANCE.fromCommande((commandeRepo.save(InventoryMapper.INSTANCE.fromCommandeDTO(commandeDTO))));
    }


    @Override
    public void depoterCommande(Long LigneId, Long depotId, Long qte) throws InventaireException {
        //recuperation ligne commande
        LigneCommande ligneCommande = ligneCommandeRepo.findById(LigneId).orElse(null);
        if(ligneCommande==null)
            throw new InventaireException("ligne commande not found");
        //verification si la commande est deja livree
        if(ligneCommande.getCommande().getEtatCommande().equals(EtatCommande.LIVREE))
            throw new InventaireException("order already delivered");
        //recuperation de depot
        Depot depot=depotRepo.findById(depotId).orElse(null);
        if(depot==null)
            throw new InventaireException("depot Not Found");

        if((ligneCommande.getQuantiteRecu()<
                        (ligneCommande.getQuantiteDepoter()+ligneCommande.getQuantiteVenduDirectement())+qte))
        {
            throw new InventaireException("Qauntite a depoter est superieur a la quantite recu");
        }
        //recuperation du stock existant
        List<Stock> stocks=stockRepo.
                findAllByDepot_DepotIdAndProduct_IdProduit(depotId,ligneCommande.getProduct().getIdProduit());
        int d=0;
        for(Stock s:stocks)
        {
            System.out.println("existe deja un stock du produit dans le depot donnée");
            log.info("quantite en stock {}",s.getQuantite());
            log.info("nouvelle quantite {}",qte);
            s.setQuantite(s.getQuantite()+qte);
            stockRepo.save(s);
            d=1;
        }
        //stocks.removeAll(stocks);
        if(d==0)
        {
            Stock stock=new Stock();
            stock.setProduct(ligneCommande.getProduct());
            stock.setDepot(depot);
            stock.setQuantite(qte);
            stockRepo.save(stock);
        }
        //ligneCommande.getCommande().setEtatCommande(EtatCommande.LIVREE);
        ligneCommande.setQuantiteDepoter(ligneCommande.getQuantiteDepoter()+qte);
        int dr=0;
        for(LigneCommande l:ligneCommande.getCommande().getLigneCommandes())
        {
            if((l.getQuantiteDepoter()+l.getQuantiteVenduDirectement())!=l.getQuantiteRecu())
                dr=1;
        }
        if(dr==0)
        {
            double somme=0;
            for(LigneCommande data:ligneCommande.getCommande().getLigneCommandes())
            {
                somme=somme+(ligneCommande.getProduct().getCout()*ligneCommande.getQuantiteRecu());
            }
            ligneCommande.getCommande().setEtatCommande(EtatCommande.LIVREE);
            operationFournisseurRepo.save(OperationFournisseur.builder().
                    fournisseurId(ligneCommande.getCommande().getFournisseur().getFournisseurId())
                    .type(typeOperationDC.CREDIT)
                    .montant(somme)
                    .date(new Date())
                    .typePaiement(TypePaiement.CLIENT_EN_COMPTE)
                    .build());
        }
        if((ligneCommande.getQuantiteDepoter()+ligneCommande.getQuantiteVenduDirectement())
                == ligneCommande.getQuantiteRecu())
            ligneCommande.setLoocked(true);
        ligneCommandeRepo.save(ligneCommande);
        commandeRepo.save(ligneCommande.getCommande());
    }
    @Override
    public void depoterCommandeCarburant(Long LigneId, List<ReservoirQte> reservoirQte) throws InventaireException {
        //recuperation ligne commande a depoter
        LigneCommande ligneCommande=ligneCommandeRepo.findById(LigneId).orElse(null);
        if(ligneCommande==null)
            throw new InventaireException("ligne commande not found");
        for(ReservoirQte data:reservoirQte)
        {
            double resteCmd=ligneCommande.getQuantiteRecu()-
                    (ligneCommande.getQuantiteDepoter()+ligneCommande.getQuantiteVenduDirectement());
            System.out.println("rest du commande:"+resteCmd);
            System.out.println("qte a depoter:"+data.getQte());
            if(data.getQte()>resteCmd)
            {
                throw new InventaireException("Qauntite a depoter est superieur a la quantite recu");
            }
            Reservoir reservoir = reservoirRepo.findById(data.getReservoirId()).orElseThrow(() -> {
                return new InventaireException("reservoir not found");
            });
            double resteReservoir=reservoir.getCapacite()-reservoir.getQuantiteTheorique();
            if(data.getQte()>resteReservoir)
                throw new InventaireException("capacite de reservoir insufisante");
            reservoir.setQuantiteTheorique(reservoir.getQuantiteTheorique()+data.getQte());
            reservoirRepo.save(reservoir);
            ligneCommande.setQuantiteDepoter((long) (ligneCommande.getQuantiteDepoter()+ data.getQte()));
            ligneCommandeRepo.save(ligneCommande);
        }
//        for (Long key:reservoirQte.keySet())
//        {
//            double resteCmd=ligneCommande.getQuantiteRecu()-
//                    (ligneCommande.getQuantiteDepoter()+ligneCommande.getQuantiteVenduDirectement());
//            System.out.println("rest du commande:"+resteCmd);
//            System.out.println("qte a depoter:"+reservoirQte.get(key));
//            if(reservoirQte.get(key)>resteCmd)
//            {
//                throw new InventaireException("Qauntite a depoter est superieur a la quantite recu");
//            }
//            Reservoir reservoir = reservoirRepo.findById(key).orElseThrow(() -> {
//                return new InventaireException("reservoir not found");
//            });
//            double resteReservoir=reservoir.getCapacite()-reservoir.getQuantiteTheorique();
//            if(reservoirQte.get(key)>resteReservoir)
//                throw new InventaireException("capacite de reservoir insufisante");
//            reservoir.setQuantiteTheorique(reservoir.getQuantiteTheorique()+reservoirQte.get(key));
//            reservoirRepo.save(reservoir);
//            ligneCommande.setQuantiteDepoter((long) (ligneCommande.getQuantiteDepoter()+reservoirQte.get(key)));
//            ligneCommandeRepo.save(ligneCommande);
//        }
        int dr=0;
        for(LigneCommande l:ligneCommande.getCommande().getLigneCommandes())
        {
            if((l.getQuantiteDepoter()+l.getQuantiteVenduDirectement())!=l.getQuantiteRecu())
                dr=1;
        }
        if(dr==0)
            ligneCommande.getCommande().setEtatCommande(EtatCommande.LIVREE);
        if((ligneCommande.getQuantiteDepoter()+ligneCommande.getQuantiteVenduDirectement())
                == ligneCommande.getQuantiteRecu())
        {
            ligneCommande.setLoocked(true);
            operationFournisseurRepo.save(OperationFournisseur.builder().
                    fournisseurId(ligneCommande.getCommande().getFournisseur().getFournisseurId())
                    .type(typeOperationDC.CREDIT)
                    .montant(ligneCommande.getProduct().getCout()*ligneCommande.getQuantiteRecu())
                    .date(new Date())
                    .typePaiement(TypePaiement.CLIENT_EN_COMPTE)
                    .build());
        }
        ligneCommandeRepo.save(ligneCommande);
        commandeRepo.save(ligneCommande.getCommande());

    }

    @Override
    public List<CommandeDTO> getAllCommandeCraburant()
    {
        return InventoryMapper.INSTANCE.fromCommande(commandeRepo.findAllByTypeCommande(TypeCommande.CARBURANT));
    }


    @Override
    public List<CommandeDTO> getAllCommandePieceHuile(){
        return InventoryMapper.INSTANCE.fromCommande(commandeRepo.findAllByTypeCommande(TypeCommande.HUILE_PIECES));
    }

    @Override
    public ObjectPagination<CommandeDTO> getAllCommande(int page, int size, String sortDirection, String sortBy, SearchCommandeRequest request){
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Commande> all = commandeRepo.search(request,pageable);
        ObjectPagination<CommandeDTO> pagination=new ObjectPagination<>();
        pagination.setContent(InventoryMapper.INSTANCE.fromCommande(all.getContent()));
        pagination.setNumber(all.getNumber());
        pagination.setSize(size);
        pagination.setTotalPages(all.getTotalPages());
        pagination.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            pagination.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            pagination.setLast(true);
        }
        return pagination;
    }


    @Override
    public ObjectPagination<LigneCommandeDTO> getDetailsCommande(Long commandeId,int page, int size, String sortDirection, String sortBy) throws InventaireException {
        Commande commande = commandeRepo.findById(commandeId).orElse(null);
        if(commande==null)
            throw new InventaireException("Commande Not Found");
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<LigneCommande> all = ligneCommandeRepo.findAllByCommande_CommandeId(commandeId,pageable);
        ObjectPagination<LigneCommandeDTO> pagination=new ObjectPagination<>();
        pagination.setContent(InventoryMapper.INSTANCE.fromLigneCommande(all.getContent()));
        pagination.setNumber(all.getNumber());
        pagination.setSize(size);
        pagination.setTotalPages(all.getTotalPages());
        pagination.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            pagination.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            pagination.setLast(true);
        }
        return pagination;
    }

    @Override
    public CommandeDTO getCommande(Long commandeId) throws InventaireException {
        Commande commande=commandeRepo.findById(commandeId).orElse(null);
        if(commande==null)
            throw new InventaireException("commande not found");
        return InventoryMapper.INSTANCE.fromCommande(commande);
    }

    @Override
    public List<ProductDTO> getAllProduct()
    {
        List<ProductDTO> collect = produitRepo.findAll().stream().map(data -> {
            if (!(data instanceof Carburant) || !(data instanceof LavageService))
                return CoreMapper.INSTANCE.fromProduct(data);
            return null;
        }).collect(Collectors.toList());
        collect.remove(null);
        return collect;
    }

    @Override
    public List<StockDTO> getAllProductByDepot(long depotId) throws InventaireException {
        Depot depot = depotRepo.findById(depotId).orElse(null);
        if(depot==null)
            throw new InventaireException("depot not found");
        List<StockDTO> collect = stockRepo.findAllByProductDepotQte(depotId).stream().map(data->{
            return InventoryMapper.INSTANCE.fromStock(data);
        }).collect(Collectors.toList());
        return collect;
    }


    //depot

    @Override
    public List<StockReservoir> getAllStockReservior(Long productId) throws InventaireException {
        Product product = produitRepo.findById(productId).orElse(null);
        if(product==null)
            throw new InventaireException("product not found");
        List<StockReservoir> stockReservoirs=new ArrayList<>();
        if(product instanceof Carburant) {
            List<Reservoir> allReservoir = reservoirRepo.findAllByCarburant_IdProduit(productId);
            for (Reservoir r:allReservoir)
            {
                StockReservoir s=new StockReservoir();
                s.setId(r.getReservoirId());
                s.setCapacite(r.getCapacite());
                s.setQte(r.getQuantiteTheorique());
                s.setNom(r.getNom());
                stockReservoirs.add(s);
            }
        }
        else if(product instanceof Huile || product instanceof PieceRechange)
        {
            List<Depot> allDepot =depotRepo.findByProduct(productId);
            for (Depot d: allDepot)
            {
                StockReservoir s=new StockReservoir();
                s.setAddres(d.getAddress());
                s.setId(d.getDepotId());
                stockReservoirs.add(s);
            }
        }
        return stockReservoirs;
    }
    //depot

    @Override
    //stock
    public StockPagination getAllByDepot(int page,int size,Long depotId,String keyword,String sortDirection,String sortBy) throws InventaireException {
        Depot depot = depotRepo.findById(depotId).orElse(null);
        if(depot==null)
            throw new InventaireException("depot not found");
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size);
        Page<Stock> all = stockRepo.findAllByProductDepot(depotId, pageable);
        StockPagination pagination=new StockPagination();
        pagination.setContent(InventoryMapper.INSTANCE.fromStock(all.getContent()));
        pagination.setSize(all.getSize());
        pagination.setNumber(all.getNumber());
        pagination.setTotalElements(all.getNumberOfElements());
        pagination.setTotalPages(all.getTotalPages());
        if(page == 0)
        {
            pagination.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            pagination.setLast(true);
        }
        return pagination;
    }

    @Override
    public List<StockDTO> stockByProduit(Long produitId) throws InventaireException {
        produitRepo.findById(produitId).orElseThrow(()->{
            return new InventaireException("produit introuvable");
        });
        List<StockDTO> collect = stockRepo.stockByProduit(produitId).stream().map(data -> {
            return InventoryMapper.INSTANCE.fromStock(data);
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public List<StockResponse> productInRepture() {
        Long plafonRepture = applicationRepo.getPlafonRepture();
        List<StockResponse> collect = stockRepo.findAllByProductInrepture(plafonRepture).stream().map(data -> {
            return StockResponse.builder()
                    .designation(data.getProduct().getNom())
                    .qte(Math.toIntExact(data.getQuantite()))
                    .depot(data.getDepot().getAddress())
                    .build();
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public List<ProductDTO> getAllProductForService() {
        List<Product> products = produitRepo.produitForOperationService();
        List<ProductDTO> collect = products.stream().map(data -> {
            return CoreMapper.INSTANCE.fromProduct(data);
        }).collect(Collectors.toList());

        List<ProductDTO> allProduct =new ArrayList<>();
        for (ProductDTO p:collect) {
            if(p!=null && !(p instanceof CarburantDTO))
                allProduct.add(p);
        }
        return allProduct;
    }



    @Override
    public List<ProductDTO> getAllService () {
        List<ProductDTO> collect = produitRepo.produitForService().stream().map(data -> {
            return CoreMapper.INSTANCE.fromProduct(data);
        }).collect(Collectors.toList());
        return collect;
    }
    //stock

    //product
    @Override
    public List<ProductDTO> getAllProductByFournisseur(Long fournisseurId,TypeCommande typeCommande) throws InventaireException {
        Fournisseur fournisseur = fournisseurRepo.findById(fournisseurId).orElse(null);
        if(fournisseur==null)
            throw new InventaireException("fournisseur not found");
        List<ProductDTO> collect = fournisseur.getProducts().stream().map(data -> {
            return CoreMapper.INSTANCE.fromProduct(data);
        }).collect(Collectors.toList());

        List<ProductDTO> productForCarburant=new ArrayList<>();

        List<ProductDTO> productForService=new ArrayList<>();

        for (ProductDTO p:collect)
        {
            if(CoreMapper.INSTANCE.fromProductDTO(p) instanceof Huile || CoreMapper.INSTANCE.fromProductDTO(p) instanceof PieceRechange)
            {
                productForService.add(p);
            }
            else if(CoreMapper.INSTANCE.fromProductDTO(p) instanceof Carburant)
            {
                productForCarburant.add(p);
            }
        }
        if(typeCommande.equals(TypeCommande.CARBURANT))
            return productForCarburant;
        else
            return productForService;
    }
    //product


    //vente direct
    @Override
    public VenteCarburantDirectDTO saveVenteDirect(long ligneCommandeId, long compteId,long employeId, TypePaiement typePaiement,long qte) throws InventaireException, GestionServicesAutoException, GestionClientException {
        compteRepo.getClientByCompteId(compteId);
        LigneCommande ligneCommande = ligneCommandeRepo.findById(ligneCommandeId).orElse(null);
        if(ligneCommande==null)
            throw new InventaireException("commande line not found");
        Commande commande = ligneCommande.getCommande();
        Compte compte = compteRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new InventaireException("client not found");
        Client client = compteRepo.getClientByCompteId(compteId);
        VenteCarburantDirect venteCarburantDirect=new VenteCarburantDirect();
        venteCarburantDirect.setCommande(commande);
        venteCarburantDirect.setClient(client);
        venteCarburantDirect.setDate(new Date());
        //calcule du reste a depoter ou a vendu directement dans la ligne donnée
        long reste = ligneCommande.getQuantiteRecu() -
                (
                        ligneCommande.getQuantiteDepoter() + ligneCommande.getQuantiteVenduDirectement()
                );
        if(qte>reste)
            throw new InventaireException(" Qauntite insufusante  il reste que "+reste+" L");
        double somme=ligneCommande.getProduct().getPrix()*qte;
        venteCarburantDirect.setMontant(somme);
        if(typePaiement.equals(TypePaiement.ESPECES))
        {
            serviceClient.credit(compteId,client.getClientId() ,somme,"versement du "+somme, FromOperation.From_Carburant,TypePaiement.ESPECES);
            serviceClient.debit(compteId,client.getClientId(),somme
                    ,"retrait de "+somme+" pour reglement vente direct du commande N°"+ligneCommande.getCommande().getCommandeId(),
                    FromOperation.From_Carburant,TypePaiement.ESPECES);

        }
        if(typePaiement.equals(TypePaiement.VIGNETTE))
        {
            serviceClient.credit(compteId,client.getClientId(),somme,"versement du "+somme+"(VIGNETTE)", FromOperation.From_Carburant,TypePaiement.VIGNETTE);
            serviceClient.debit(compteId,client.getClientId(),somme
                    ,"retrait de "+somme+" pour reglement vente direct du commande N°"+ligneCommande.getCommande().getCommandeId(),
                    FromOperation.From_Carburant,TypePaiement.VIGNETTE);
        }
        if(typePaiement.equals(TypePaiement.CARTE_GICHET))
        {
            serviceClient.credit(compteId,client.getClientId(),somme,"versement du "+somme+"(carte guichet)", FromOperation.From_Carburant,TypePaiement.CARTE_GICHET);
            serviceClient.debit(compteId,client.getClientId(),somme
                    ,"retrait de "+somme+" pour reglement vente direct du commande N°"+ligneCommande.getCommande().getCommandeId(),
                    FromOperation.From_Carburant,TypePaiement.CARTE_GICHET);
        }
        if(typePaiement.equals(TypePaiement.CHEQUE))
        {
            serviceClient.credit(compteId,client.getClientId(),somme,"versement du "+somme+"(Cheque)", FromOperation.From_Carburant,TypePaiement.CHEQUE);
            serviceClient.debit(compteId,client.getClientId(),somme
                    ,"retrait de "+somme+" pour reglement vente direct du commande N°"+ligneCommande.getCommande().getCommandeId(),
                    FromOperation.From_Carburant,TypePaiement.CHEQUE);
        }
        if(typePaiement.equals(TypePaiement.CARTE_FIDELITE))
        {
            serviceClient.credit(compteId,client.getClientId(),somme,"versement du "+somme+"(CARTE_FIDELITE)", FromOperation.From_Carburant,TypePaiement.CARTE_FIDELITE);
            serviceClient.debit(compteId,client.getClientId(),somme
                    ,"retrait de "+somme+" pour reglement vente direct du commande N°"+ligneCommande.getCommande().getCommandeId(),
                    FromOperation.From_Carburant,TypePaiement.CARTE_FIDELITE);
        }
        if(typePaiement.equals(TypePaiement.CLIENT_EN_COMPTE))
        {
            serviceClient.debit(compteId,client.getClientId(),somme
                    ,"retrait de "+somme+" pour reglement vente direct du commande N°"+ligneCommande.getCommande().getCommandeId(),
                    FromOperation.From_Carburant,TypePaiement.CLIENT_EN_COMPTE);
        }
        commandeRepo.save(commande);
        venteCarburantDirect.setIndexer(false);
        VenteCarburantDirect save = venteCarburantDirectRepo.save(venteCarburantDirect);
        ligneCommande.setQuantiteVenduDirectement(ligneCommande.getQuantiteVenduDirectement()+qte);
        LigneCommande lc=ligneCommandeRepo.save(ligneCommande);
        int dr=0;
        for(LigneCommande l:lc.getCommande().getLigneCommandes())
        {
            if((l.getQuantiteDepoter()+l.getQuantiteVenduDirectement())!=l.getQuantiteRecu())
                dr=1;
        }
        if(dr==0)
        {
            double sommeLigne=0;
            for(LigneCommande data:lc.getCommande().getLigneCommandes())
            {
                sommeLigne=sommeLigne+(ligneCommande.getProduct().getCout()*ligneCommande.getQuantiteRecu());
            }
            operationFournisseurRepo.save(OperationFournisseur.builder().
                    fournisseurId(ligneCommande.getCommande().getFournisseur().getFournisseurId())
                    .type(typeOperationDC.CREDIT)
                    .montant(sommeLigne)
                    .date(new Date())
                    .typePaiement(TypePaiement.CLIENT_EN_COMPTE)
                    .build());
            lc.getCommande().setEtatCommande(EtatCommande.LIVREE);
        }
        commandeRepo.save(lc.getCommande());
        if((ligneCommande.getQuantiteDepoter()+ligneCommande.getQuantiteVenduDirectement())
                == ligneCommande.getQuantiteRecu())
            lc.setLoocked(true);
        ligneCommandeRepo.save(lc);
        return CoreMapper.INSTANCE.fromVenteDirect(save);
    }

    @Override
    public ObjectPagination<VenteCarburantDirectDTO> getAllVente(int page, int size, String sortBy, String sortDirection, SearchVenteDirectRequest request) {

        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<VenteCarburantDirect> all = venteCarburantDirectRepo.search(pageable,request);
        ObjectPagination<VenteCarburantDirectDTO> paginationDTO=new ObjectPagination<>();
        paginationDTO.setContent(CoreMapper.INSTANCE.fromVenteDirect(all.getContent()));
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
    public CommandeDTO saveDetailsDepotage(DetailsDepotageReq req) throws InventaireException {
        Commande commande = commandeRepo.findById(req.getCommandId()).orElseThrow(() -> {
            return new InventaireException("commande introuvable");
        });
        commande.setFactureN(req.getFactureN());
        commande.setLivraissonN(req.getLivraissonN());
        commande.setMatCam(req.getMatCam());
        commande.setMatChauf(req.getMatChauf());
        commande.setTransport(req.getTransport());
        commande.setDescription(req.getDescription());
        Commande save = commandeRepo.save(commande);
        return InventoryMapper.INSTANCE.fromCommande(save);
    }

    @Override
    public Map<String, Double> totalStock() {
        List<Stock> allStock = stockRepo.findAll();
        List<Reservoir> allReservoir = reservoirRepo.findAll();
        Map<String,Double> stock=new HashMap<>();
        AtomicReference<Double> sommeHuile= new AtomicReference<>((double) 0);
        AtomicReference<Double> sommePiece= new AtomicReference<>((double) 0);
        AtomicReference<Double> sommeCarburant= new AtomicReference<>((double) 0);
        allStock.forEach(data->{
            if(data.getProduct() instanceof Huile)
            {
                sommeHuile.set(sommeHuile.get() + (data.getProduct().getCout() * data.getQuantite()));
            }
            else if(data.getProduct() instanceof PieceRechange)
            {
                sommePiece.set(sommePiece.get() + (data.getProduct().getCout() * data.getQuantite()));
            }
        });
        allReservoir.forEach(data->{
            sommeCarburant.set(sommeCarburant.get() + (data.getCarburant().getCout() * data.getQuantiteTheorique()));
        });

        stock.put("carburant", sommeCarburant.get());
        stock.put("piece", sommePiece.get());
        stock.put("huile", sommeHuile.get());
        return stock;
    }

    @Override
    public List<ProductDTO> getAllProduit() {
        List<Product> all = produitRepo.findAll();
        return CoreMapper.INSTANCE.fromProduct(all);
    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO) throws InventaireException {
        Optional<Product> product = produitRepo.findById(productDTO.getIdProduit());
        if(product.isPresent())
        {
            product.get().setCout(productDTO.getCout());
            product.get().setPrix(productDTO.getPrix());
            product.get().setNom(productDTO.getNom());
            product.get().setRef(productDTO.getRef());
            Product save = produitRepo.save(product.get());
            return CoreMapper.INSTANCE.fromProduct(save);
        }
        throw new InventaireException("product not found");
    }

    @Override
    public List<OperationFournisseur> getAllOperatioByFournisseur(Long id) throws InventaireException {
        Optional<Fournisseur> byId = fournisseurRepo.findById(id);
        if(!byId.isPresent())
            throw new InventaireException("Fournisseur not found");
        return operationFournisseurRepo.findAllByFournisseur_FournisseurId(id);
    }

    @Override
    public OperationFournisseur saveOperationFournisseur(OperationFournisseurRequest request) throws InventaireException {
        Optional<Fournisseur> fournisseur = fournisseurRepo.findById(request.getFournisseurId());
        if(!fournisseur.isPresent())
            throw new InventaireException("Fournisseur not found");
        OperationFournisseur operationFournisseur=OperationFournisseur.builder()
                .fournisseurId(fournisseur.get().getFournisseurId())
                .type(request.getType())
                .typePaiement(request.getTypePaiement())
                .date(new Date())
                .montant(request.getMontant())
                .build();
        return operationFournisseurRepo.save(operationFournisseur);
    }

    @Override
    public List<OperationFournisseurResponse> getAccountHistory(Long compteId) {
       return operationFournisseurRepo.findAllByFournisseur_FournisseurId(compteId).stream().map(data->{
            return OperationFournisseurResponse.builder().
                    typePaiment(data.getTypePaiement().toString())
                    .type(data.getType().toString())
                    .date(data.getDate())
                    .description("")
                    .montant(data.getMontant())
                    .build();
        }).collect(Collectors.toList());
    }
    //vente direct
}
