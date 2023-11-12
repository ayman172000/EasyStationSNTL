package org.arinfo.easystation.features.inventaire.services;

import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.dto.ProductPagination;
import org.arinfo.easystation.features.gestionCarburant.dto.VenteCarburantDirectDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchVenteDirectRequest;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionServiceAuto.dto.HuileDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.LavageServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.PieceRechangeDTO;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.inventaire.dto.*;
import org.arinfo.easystation.features.inventaire.dto.request.DetailsDepotageReq;
import org.arinfo.easystation.features.inventaire.dto.request.OperationFournisseurRequest;
import org.arinfo.easystation.features.inventaire.dto.request.SearchCommandeRequest;
import org.arinfo.easystation.features.inventaire.dto.request.SearchFournisseurDTO;
import org.arinfo.easystation.features.inventaire.dto.response.FournisseurPaginationDTO;
import org.arinfo.easystation.features.inventaire.dto.response.OperationFournisseurResponse;
import org.arinfo.easystation.features.inventaire.dto.response.StockPagination;
import org.arinfo.easystation.features.inventaire.dto.response.StockResponse;
import org.arinfo.easystation.features.inventaire.entities.OperationFournisseur;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;
import org.arinfo.easystation.features.inventaire.exceptions.InventaireException;
import org.arinfo.easystation.utils.ObjectPagination;

import java.util.List;
import java.util.Map;

public interface InventoryService {
    FournisseurDTO saveFournisseur(FournisseurDTO fournisseurDTO);
    FournisseurDTO updateFournisseur(FournisseurDTO fournisseurDTO) throws InventaireException;
    FournisseurDTO getFournisseur(Long fournisseurId) throws InventaireException;
    FournisseurPaginationDTO getAllFournisseurs(int page, int size, String sortDirection, String sortBy, SearchFournisseurDTO searchFournisseurDTO);
    List<FournisseurDTO> getAllFournisseurs();
    void deleteFournisseur(Long fournisseurId) throws InventaireException;

    //depot
    DepotDTO saveDepot(DepotDTO depotDTO);
    DepotDTO updateDepot(DepotDTO depotDTO);
    DepotDTO getDepot(Long depotId) throws InventaireException ;
    void deleteDepot(Long depotId) throws InventaireException;
    List<DepotDTO> getListDepot();
    //depot


    //stock
    void productToDepot(long depotId,long productId,long qte) throws InventaireException;
    List<ProductDTO> getProductInRepture();
    //stock




    //huile
    void saveHuile(PieceRequest request) throws InventaireException;
    HuileDTO updateHuile(HuileDTO huileDTO);
    void deleteHuile(Long huileId) throws InventaireException;
    //huile

    //piece
    void savePiece (PieceRequest request) throws InventaireException;
    PieceRechangeDTO updatePiece(PieceRechangeDTO pieceRechangeDTO);
    void deletePiece(Long pieceId) throws InventaireException;
    //piece

    //lavage
    LavageServiceDTO saveService(LavageServiceDTO lavageServiceDTO);
    LavageServiceDTO updateServic(LavageServiceDTO lavageServiceDTO);
    void deleteService(Long serviceId) throws InventaireException;
    //lavage


    //commande
    CommandeDTO saveCommande(Long fournisseurId, TypeCommande typeCommande,String refCommande) throws InventaireException;

    void deleteCommande(Long commandeId) throws InventaireException;

    ObjectPagination<CommandeDTO> getAllCmdByFournisseur(Long fournisseurId,int page,int size,String sortDirection,String sortBy) throws InventaireException;

    LigneCommandeDTO saveLigneCommande(long commandeId, long productId, Long qte) throws InventaireException;
    void deleteLingneCommande(Long ligneId) throws InventaireException;
    LigneCommandeDTO updateLigne(LigneCommandeDTO  ligneCommandeDTO) throws InventaireException;
    CommandeDTO updateCommande(CommandeDTO commandeDTO);

    void depoterCommande(Long LigneId, Long depotId, Long qte) throws InventaireException;


    void depoterCommandeCarburant(Long LigneId, Map<Long,Double> reservoirQte) throws InventaireException;

    List<CommandeDTO> getAllCommandeCraburant();

    List<CommandeDTO> getAllCommandePieceHuile();

    ObjectPagination<CommandeDTO> getAllCommande(int page, int size, String sortDirection, String sortBy, SearchCommandeRequest request);

    ObjectPagination<LigneCommandeDTO> getDetailsCommande(Long commandeId,int page, int size, String sortDirection, String sortBy) throws InventaireException;

    CommandeDTO getCommande(Long commandeId) throws InventaireException;

    List<ProductDTO> getAllProduct();

    List<StockDTO> getAllProductByDepot(long depotId) throws InventaireException;

    List<StockReservoir> getAllStockReservior(Long productId) throws InventaireException;

    //stock
    StockPagination getAllByDepot(int page,int size,Long depotId,String keyword,String sortDirection,String sortBy) throws InventaireException;


    //commande


    List<StockDTO> stockByProduit(Long produitId) throws InventaireException;

    List<StockResponse> productInRepture();

    List<ProductDTO> getAllProductForService();

    List<ProductDTO> getAllService();

    //product
    List<ProductDTO> getAllProductByFournisseur(Long fournisseurId,TypeCommande typeCommande) throws InventaireException;

    //vente direct
    VenteCarburantDirectDTO saveVenteDirect(long ligneCommandeId, long compteId, long employeId, TypePaiement typePaiement, long qte) throws InventaireException, GestionServicesAutoException, GestionClientException;

    ObjectPagination<VenteCarburantDirectDTO> getAllVente(int page, int size, String sortBy, String sortDirection, SearchVenteDirectRequest request);

    CommandeDTO saveDetailsDepotage(DetailsDepotageReq req) throws InventaireException;

    Map<String,Double> totalStock();



    List<ProductDTO> getAllProduit();

    ProductDTO updateProduct(ProductDTO productDTO) throws InventaireException;

    List<OperationFournisseur> getAllOperatioByFournisseur(Long id) throws InventaireException;

    OperationFournisseur saveOperationFournisseur(OperationFournisseurRequest request) throws InventaireException;

    List<OperationFournisseurResponse> getAccountHistory(Long compteId);
}
