package org.arinfo.easystation.features.inventaire.web;

import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.dto.ProductPagination;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.VenteCarburantDirectDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchVenteDirectRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionServiceAuto.dto.HuileDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.LavageServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.PieceRechangeDTO;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.inventaire.dto.*;
import org.arinfo.easystation.features.inventaire.dto.request.*;
import org.arinfo.easystation.features.inventaire.dto.response.FournisseurPaginationDTO;
import org.arinfo.easystation.features.inventaire.dto.response.OperationFournisseurResponse;
import org.arinfo.easystation.features.inventaire.dto.response.StockPagination;
import org.arinfo.easystation.features.inventaire.dto.response.StockResponse;
import org.arinfo.easystation.features.inventaire.entities.OperationFournisseur;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;
import org.arinfo.easystation.features.inventaire.exceptions.InventaireException;
import org.arinfo.easystation.features.inventaire.services.InventoryService;
import org.arinfo.easystation.utils.ObjectPagination;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("easy-station")
@CrossOrigin("*")
public class InventoryController {
    private final InventoryService service;

    @PostMapping("/fournisseurs")
    public FournisseurDTO saveFournisseur(@RequestBody FournisseurDTO fournisseurDTO) {
        return service.saveFournisseur(fournisseurDTO);
    }

    @PostMapping("/fournisseurs/account")
    public OperationFournisseur saveOperationFournisseur(@RequestBody OperationFournisseurRequest request) throws InventaireException {
        return service.saveOperationFournisseur(request);
    }

    @GetMapping("/fournisseurs/account/{compteId}/history")
    public List<OperationFournisseurResponse> getHistory(@PathVariable(name = "compteId") Long compteId)  {
        return service.getAccountHistory(compteId);
    }

    @GetMapping("fournisseurs/operations/{id}")
    public List<OperationFournisseur> getAllOperationByFournisseur(@PathVariable(name = "id") Long id) throws InventaireException {
        return service.getAllOperatioByFournisseur(id);
    }

    @PutMapping("product/{id}")
    public ProductDTO updateProduct (@RequestBody ProductDTO productDTO,@PathVariable(name = "id") Long id) throws InventaireException {
        productDTO.setIdProduit(id);
        return service.updateProduct(productDTO);
    }

    @PutMapping("fournisseurs/{id}")
    public FournisseurDTO updateFournisseur(@PathVariable(name = "id") Long fournisseurId, @RequestBody FournisseurDTO fournisseurDTO) throws InventaireException {
        fournisseurDTO.setFournisseurId(fournisseurId);
        return service.updateFournisseur(fournisseurDTO);
    }

    @DeleteMapping("fournisseurs/{id}")
    public void deleteFournisseur(@PathVariable(name = "id") Long fournisseurId) throws InventaireException {
        service.deleteFournisseur(fournisseurId);
    }

    @GetMapping("fournisseurs/{id}")
    public FournisseurDTO getFournisseur(@PathVariable(name = "id") Long fournisseurId) throws InventaireException {
        return service.getFournisseur(fournisseurId);
    }

    @PostMapping("fournisseurs/search")
    public FournisseurPaginationDTO searchFournisseur(@RequestParam(name = "page", defaultValue = "0") int page,
                                                      @RequestParam(name = "size", defaultValue = "5") int size,
                                                      @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                                      @RequestParam(name = "sortby", defaultValue = "") String sortBy,
                                                      @RequestBody SearchFournisseurDTO searchFournisseurDTO) {
        return service.getAllFournisseurs(page, size, sortDirection, sortBy, searchFournisseurDTO);
    }

    @GetMapping("fournisseurs")
    public List<FournisseurDTO> getAllFournisseur() {
        return service.getAllFournisseurs();
    }

    //depot
    @PostMapping("/depot")
    public DepotDTO saveDepot(@RequestBody DepotDTO depotDTO) {
        return service.saveDepot(depotDTO);
    }

    @PutMapping("/depot/{depotId}")
    public DepotDTO updateDepot(@PathVariable(name = "depotId") Long depotId, @RequestBody DepotDTO depotDTO) {
        depotDTO.setDepotId(depotId);
        return service.updateDepot(depotDTO);
    }

    /*@GetMapping("/depot/{depotId}")
    public  DepotDTO getDepot(@PathVariable(name = "depotId") Long depotId) throws DepotNotFoundException {
        return service.getDepot(depotId);
    }*/

    /*@DeleteMapping("/depot/{depotId}")
    public void deleteDepot(@PathVariable(name = "depotId") Long depotId) throws DepotNotFoundException {
        service.deleteDepot(depotId);
    }*/

    @GetMapping("/depot")
    public List<DepotDTO> getAllDepot() {
        return service.getListDepot();
    }

    //depot
    //huile
    @PostMapping("/huile")
    public void saveHuile(@RequestBody PieceRequest request) throws InventaireException {
        service.saveHuile(request);
    }

    @PutMapping("/huile/{id}")
    public HuileDTO updateHuile(@PathVariable(name = "id") Long HuileId, @RequestBody HuileDTO huileDTO) {
        huileDTO.setIdProduit(HuileId);
        return service.updateHuile(huileDTO);
    }

    @DeleteMapping("/huile/{id}")
    public void deleteHuile(@PathVariable(name = "id") Long huileId) throws InventaireException {
        service.deleteHuile(huileId);
    }
    //huile


    //piece
    @PostMapping("/pieceDeRechange")
    public void savePiece(@RequestBody PieceRequest request) throws InventaireException {
        service.savePiece(request);
    }

    @PutMapping("/pieceDeRechange/{id}")
    public PieceRechangeDTO updatepiece(@PathVariable(name = "id") Long pieceId, @RequestBody PieceRechangeDTO pieceRechangeDTO) {
        pieceRechangeDTO.setIdProduit(pieceId);
        return service.updatePiece(pieceRechangeDTO);
    }

    @DeleteMapping("/pieceDeRechange/{id}")
    public void deletePiece(@PathVariable(name = "id") Long pieceId) throws InventaireException {
        service.deletePiece(pieceId);
    }
    //piece


    //lavage
    @PostMapping("/lavageService")
    public LavageServiceDTO saveService(@RequestBody LavageServiceDTO request) {
        return service.saveService(request);
    }

    @PutMapping("/lavageService/{id}")
    public LavageServiceDTO updatepiece(@PathVariable(name = "id") Long serviceId, @RequestBody LavageServiceDTO lavageServiceDTO) {
        lavageServiceDTO.setIdProduit(serviceId);
        return service.updateServic(lavageServiceDTO);
    }

    @DeleteMapping("/lavageService/{id}")
    public void deleteService(@PathVariable(name = "id") Long serviceId) throws InventaireException {
        service.deleteService(serviceId);
    }
    //lavage


    //commande
    @GetMapping("/commande/fournisseur/{id}")
    public ObjectPagination<CommandeDTO> getAllCmdByFournisseur(@PathVariable(name = "id") Long id,
                                                                @RequestParam(name = "page",defaultValue = "0") int page,
                                                                @RequestParam(name = "size",defaultValue = "5") int size,
                                                                @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                                                @RequestParam(name = "sortby",defaultValue = "") String sortBy) throws InventaireException {
        return this.service.getAllCmdByFournisseur(id,page,size,sortDirection,sortBy);
    }

    @DeleteMapping("/commande/{id}")
    public void deleteCommande(@PathVariable(name = "id") Long commandeId) throws InventaireException {
        this.service.deleteCommande(commandeId);
    }

    @PostMapping("/commande")
    public CommandeDTO InitialiserCommande(@RequestBody initialCommandeRequest request) throws InventaireException {
        return service.saveCommande(request.getFournisseurId(), request.getTypeCommande(),request.getRefCommande());
    }

    @PostMapping("/commande/details")
    public LigneCommandeDTO insertLigneCommande(@RequestBody LigneCommandeRequest request) throws InventaireException {
        return service.saveLigneCommande(request.getCommandeId(), request.getProductId(), request.getQte());
    }

    @DeleteMapping("/commande/details/{id}")
    public void deleteLigne(@PathVariable(name = "id") Long ligneId) throws InventaireException {
        service.deleteLingneCommande(ligneId);
    }

    @PutMapping("/commande/details/{id}")
    public LigneCommandeDTO updateLigne(@PathVariable(name = "id") Long ligneId,
                                        @RequestBody LigneCommandeDTO ligneCommandeDTO) throws InventaireException {
        ligneCommandeDTO.setId(ligneId);
        return service.updateLigne(ligneCommandeDTO);
    }

    @PutMapping("/commande/{id}")
    public CommandeDTO updateCommande(@PathVariable(name = "id") Long Id,
                                      @RequestBody CommandeDTO commandeDTO) {
        commandeDTO.setCommandeId(Id);
        return service.updateCommande(commandeDTO);
    }

    @GetMapping("/commande/{id}")
    public CommandeDTO getCommandeById(@PathVariable(name = "id") Long id) throws InventaireException {
        return this.service.getCommande(id);
    }


    @PostMapping("/commande/details/depotage")
    public void depoterCommande(@RequestBody DepotageRequest request) throws InventaireException {
        service.depoterCommande(request.getLigneId(), request.getDepotId(), request.getQte());
    }

    @PostMapping("/commande/details/depotageCarburant")
    public void depoterCommandeCarburant(@RequestBody DepotageCarburantRequest request) throws InventaireException {
        service.depoterCommandeCarburant(request.getLigneId(), request.getReservoirQte());
    }

    @PatchMapping("/commande/detailsDepotage")
    public CommandeDTO saveDetailsDepotage(@RequestBody DetailsDepotageReq req) throws InventaireException {
        return service.saveDetailsDepotage(req);
    }


    @GetMapping("/commande/carburant")
    public List<CommandeDTO> getAllCarburantCommande() {
        return service.getAllCommandeCraburant();
    }

    @GetMapping("/commande/huile_pieces")
    public List<CommandeDTO> getAllCarburantHuilePieces() {
        return service.getAllCommandePieceHuile();
    }

    @GetMapping("/commande/details/{id}")
    public ObjectPagination<LigneCommandeDTO> getDetailsCommande(@PathVariable(name = "id") Long commandeId,
                                                                 @RequestParam(name = "page", defaultValue = "0") int page,
                                                                 @RequestParam(name = "size", defaultValue = "5") int size,
                                                                 @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                                                 @RequestParam(name = "sortby", defaultValue = "") String sortBy) throws InventaireException {
        return service.getDetailsCommande(commandeId, page, size, sortDirection, sortBy);
    }

    @GetMapping("/commande")
    public ObjectPagination<CommandeDTO> getAllCommande(@RequestParam(name = "page", defaultValue = "0") int page,
                                                        @RequestParam(name = "size", defaultValue = "5") int size,
                                                        @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                                        @RequestParam(name = "sortby", defaultValue = "") String sortBy,
                                                        @RequestParam(name = "fournisseur",required = false) String fournisseur,
                                                        @RequestParam(name = "type",required = false) String type,
                                                        @RequestParam(name = "etat",required = false) String etat,
                                                        @RequestParam(name = "fournisseurId",required = false) Long fournisseurId,
                                                        @RequestParam(name = "date",required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date
    ) {
        SearchCommandeRequest request=new SearchCommandeRequest();
        request.setDateCommande(date!=null?date:null);
        request.setEtatCommande(etat!=""? EtatCommande.valueOf(etat):null);
        request.setTypeCommande(type!=""? TypeCommande.valueOf(type):null);
        request.setFournisseur(fournisseur!=null?"%"+fournisseur+"%":null);
        request.setFourniseurId(fournisseurId!=0?fournisseurId:null);
        return service.getAllCommande(page, size, sortDirection, sortBy,request);
    }

    //commande

    //product

    @GetMapping("/product/depot/{id}")
    public List<StockDTO> getAllProduitByDepot(@PathVariable(name = "id") long depotId) throws InventaireException {
        return service.getAllProductByDepot(depotId);
    }

    @GetMapping("/products")
    public List<ProductDTO> getAllProduct() {
        List<ProductDTO> allProduct = new ArrayList<>();
        for (ProductDTO p : service.getAllProduct()) {
            if (p != null)
                allProduct.add(p);
        }
        return allProduct;
    }


    @GetMapping("/product-for-operation")
    public List<ProductDTO> getAllProductForOperation() {
        return service.getAllProductForService();
    }

    @GetMapping("/products/operation")
    public List<ProductDTO> getAllProductForOperations() {
        return service.getAllProductForService();
    }

    @GetMapping("/service")
    public List<ProductDTO> getAllProductForService() {
        service.getAllProduct();
        List<ProductDTO> allProduct = new ArrayList<>();
        for (ProductDTO p : service.getAllService()) {
            allProduct.add(p);
        }
        return allProduct;
    }
    //product

    //stockReservoir
    @GetMapping("/stockReservoir/{id}")
    public List<StockReservoir> getStockReservoirByProduct(@PathVariable(name = "id") Long productId) throws InventaireException {
        return service.getAllStockReservior(productId);
    }
    //stockReservoir

    //stock
    @GetMapping("/stock/depot/{id}")
    public StockPagination getAllByDepot(@PathVariable(name = "id") Long id,
                                         @RequestParam(name = "page", defaultValue = "0") int page,
                                         @RequestParam(name = "size", defaultValue = "5") int size,
                                         @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                         @RequestParam(name = "sortby", defaultValue = "product.nom") String sortBy,
                                         @RequestParam(name = "keyword", defaultValue = "") String keyword) throws InventaireException {
        return this.service.getAllByDepot(page, size, id, keyword, sortDirection, sortBy);
    }
    //stock

    @GetMapping("/productInRepture")
    public List<StockResponse> productInRepture() {
        return service.productInRepture();
    }

    @GetMapping("/stock/produit/{produitId}")
    public List<StockDTO> stockByProduit(@PathVariable(name = "produitId") Long produitId) throws InventaireException {
        return service.stockByProduit(produitId);
    }

    @GetMapping("/productByFournisseur/{id}/{type}")
    public List<ProductDTO> getAllProductByFournisseur(@PathVariable(name = "id") long id,
                                                       @PathVariable("type") TypeCommande typeCommande) throws InventaireException {
        return service.getAllProductByFournisseur(id, typeCommande);
    }

    //venteDirect
    @GetMapping("commande/venteDirect")
    public ObjectPagination<VenteCarburantDirectDTO> getAllVente(@RequestParam(name = "page", defaultValue = "0") int page,
                                                     @RequestParam(name = "size", defaultValue = "5") int size,
                                                     @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                                     @RequestParam(name = "sortby", defaultValue = "") String sortBy,
                                                     @RequestParam(name = "date", required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date,
                                                     @RequestParam(name = "montant",required = false) Double montant,
                                                     @RequestParam(name = "client", required = false) String client,
                                                     @RequestParam(name = "commande", required = false) Long commande)
            {
                SearchVenteDirectRequest request=new SearchVenteDirectRequest();
                request.setClient(client!=null?"%"+ client +"%":null);
                request.setDate(date!=null?date:null);
                request.setCommande(commande!=null?commande:null);
                request.setMontant(montant!=null?montant:null);
        return service.getAllVente(page,size,sortBy,sortDirection,request);
    }

    @PostMapping("commande/venteDirect")
    public VenteCarburantDirectDTO saveVente(@RequestBody VenteDirectRequest request) throws InventaireException, GestionServicesAutoException, GestionClientException {
        return service.saveVenteDirect(request.getLigneCommandeId(), request.getCompteId(), request.getEmployeId(), request.getTypePaiement(), request.getQte());
    }
    //venteDirect


    @GetMapping("produitService/recap")
    public Map<String, Double> recap() {
        return service.totalStock();
    }


}
