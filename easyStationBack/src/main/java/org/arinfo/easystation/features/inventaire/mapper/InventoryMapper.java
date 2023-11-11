package org.arinfo.easystation.features.inventaire.mapper;


import org.arinfo.easystation.features.gestionCarburant.mapper.GestionCarburantMapper;
import org.arinfo.easystation.features.inventaire.dto.*;
import org.arinfo.easystation.features.inventaire.entities.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface InventoryMapper {
    InventoryMapper INSTANCE = Mappers.getMapper(InventoryMapper.class );

    Fournisseur fromFournisseurDtoToFournisseur(FournisseurDTO fournisseurDTO);
    List<Fournisseur> fromFournisseurDtoToFournisseur(List<FournisseurDTO> fournisseurDTO);

    FournisseurDTO fromFournisseurToFournisseurDto(Fournisseur fournisseur);
    List<FournisseurDTO> fromFournisseurToFournisseurDto(List<Fournisseur> fournisseur);

    Commande fromCommandeDTO(CommandeDTO commandeDTO);
    CommandeDTO fromCommande(Commande commande);
    List<Commande> fromCommandeDTO(List<CommandeDTO> commandeDTO);
    List<CommandeDTO> fromCommande(List<Commande> commande);

    Depot fromDepotDTO(DepotDTO depotDTO);
    DepotDTO fromDepot(Depot depot);
    List<Depot> fromDepotDTO(List<DepotDTO> depotDTO);
    List<DepotDTO> fromDepot(List<Depot> depot);

    LigneCommande fromLigneCommandeDTO(LigneCommandeDTO ligneCommandeDTO);
    LigneCommandeDTO fromLigneCommande(LigneCommande ligneCommande);
    List<LigneCommande> fromLigneCommandeDTO(List<LigneCommandeDTO> ligneCommandeDTO);
    List<LigneCommandeDTO> fromLigneCommande(List<LigneCommande> ligneCommande);

    Stock fromStockDTO(StockDTO stockDTO);
    StockDTO fromStock(Stock stock);
    List<Stock> fromStockDTO(List<StockDTO> stockDTO);
    List<StockDTO> fromStock(List<Stock> stock);

}
