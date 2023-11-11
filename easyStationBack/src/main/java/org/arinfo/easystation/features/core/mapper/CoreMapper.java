package org.arinfo.easystation.features.core.mapper;


import org.arinfo.easystation.features.core.dto.CaisseDTO;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.core.entities.Caisse;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.gestionCarburant.dto.BilanEnMatiereDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.VenteCarburantDirectDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.BilanEnMatiere;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.arinfo.easystation.features.gestionServiceAuto.dto.VenteHuilePompisteDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CoreMapper {
    CoreMapper INSTANCE = Mappers.getMapper( CoreMapper.class );

    Product fromProductDTO(ProductDTO productDTO);
    ProductDTO fromProduct(Product product);
    List<Product> fromProductDTO(List<ProductDTO> productDTO);
    List<ProductDTO> fromProduct(List<Product> product);

    VenteCarburantDirect fromVenteDirectDTO(VenteCarburantDirectDTO venteCarburantDirectDTO);
    VenteCarburantDirectDTO fromVenteDirect(VenteCarburantDirect venteCarburantDirect);
    List<VenteCarburantDirect> fromVenteDirectDTO(List<VenteCarburantDirectDTO> venteCarburantDirectDTO);
    List<VenteCarburantDirectDTO> fromVenteDirect(List<VenteCarburantDirect> venteCarburantDirect);

    Caisse fromCaisseDTO(CaisseDTO caisseDTO);
    CaisseDTO fromCaisse(Caisse caisse);
    List<Caisse> fromCaisseDTO(List<CaisseDTO> caisseDTO);
    List<CaisseDTO> fromCaisse(List<Caisse> caisse);

    BilanEnMatiereDTO fromBilan(BilanEnMatiere bilanEnMatiere);
    List<BilanEnMatiereDTO> fromBilan(List<BilanEnMatiere> bilanEnMatiere);

    BilanEnMatiere fromBilanDto(BilanEnMatiereDTO bilanEnMatiereDTO);
    List<BilanEnMatiere> fromBilanDto(List<BilanEnMatiereDTO> bilanEnMatiereDTO);

    FicheVenteJour fromFicheDto(FicheVenteJourDTO ficheVenteJourDTO);
    List<FicheVenteJour> fromFicheDto(List<FicheVenteJourDTO> ficheVenteJourDTO);

    FicheVenteJourDTO fromFiche(FicheVenteJour ficheVenteJour);
    List<FicheVenteJourDTO> fromFiche(List<FicheVenteJour> ficheVenteJour);

    VenteHuilePompiste fromVenteHuilePompisteDto(VenteHuilePompisteDTO venteHuilePompisteDTO);
    List<VenteHuilePompiste> fromVenteHuilePompisteDto(List<VenteHuilePompisteDTO> venteHuilePompisteDTO);

    VenteHuilePompisteDTO fromVenteHuilePompiste(VenteHuilePompiste venteHuilePompiste);
    List<VenteHuilePompisteDTO> fromVenteHuilePompiste(List<VenteHuilePompiste> venteHuilePompiste);

}
