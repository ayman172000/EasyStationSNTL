package org.arinfo.easystation.features.gestionServiceAuto.mapper;


import org.arinfo.easystation.features.gestionServiceAuto.dto.*;
import org.arinfo.easystation.features.gestionServiceAuto.entities.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GestionServiceAutoMapper {
    GestionServiceAutoMapper INSTANCE = Mappers.getMapper( GestionServiceAutoMapper.class );

    DetailsOperationService fromDetailOperationserviceDTO(DetailsOperationServiceDTO detailsOperationServiceDTO);
    List<DetailsOperationService> fromDetailOperationserviceDTO(List<DetailsOperationServiceDTO> detailsOperationServiceDTO);
    DetailsOperationServiceDTO fromDetailOperationservice(DetailsOperationService detailsOperationService);
    List<DetailsOperationServiceDTO> fromDetailOperationservice(List<DetailsOperationService> detailsOperationService);

    Huile fromHuileDTO(HuileDTO huileDTO);
    List<Huile> fromHuileDTO(List<HuileDTO> huileDTO);
    HuileDTO fromhuile(Huile huile);
    List<HuileDTO> fromhuile(List<Huile> huile);

    LavageServiceDTO fromLavage(LavageService lavageService);
    List<LavageServiceDTO> fromLavage(List<LavageService> lavageService);
    LavageService fromLavageDTO(LavageServiceDTO lavageServiceDTO);
    List<LavageService> fromLavageDTO(List<LavageServiceDTO> lavageServiceDTO);

    Operateur fromOperateurDTO(OperateurDTO operateurDTO);
    List<Operateur> fromOperateurDTO(List<OperateurDTO> operateurDTO);
    OperateurDTO fromOperateur(Operateur operateur);
    List<OperateurDTO> fromOperateur(List<Operateur> operateur);

    OperationService fromOperationserviceDTO(OperationServiceDTO operationServiceDTO);
    List<OperationService> fromOperationserviceDTO(List<OperationServiceDTO> operationServiceDTO);
    OperationServiceDTO fromOperationService(OperationService operationService);
    List<OperationServiceDTO> fromOperationService(List<OperationService> operationService);

    PieceRechange fromPieceDTO(PieceRechangeDTO pieceRechangeDTO);
    List<PieceRechange> fromPieceDTO(List<PieceRechangeDTO> pieceRechangeDTO);
    PieceRechangeDTO fromPiece(PieceRechange pieceRechange);
    List<PieceRechangeDTO> fromPiece(List<PieceRechange> pieceRechange);

    VenteHuilePompiste fromVenteHuile(VenteHuilePompisteDTO venteHuilePompisteDTO);
    List<VenteHuilePompiste> fromVenteHuile(List<VenteHuilePompisteDTO> venteHuilePompisteDTO);
    VenteHuilePompisteDTO fromVenteHuileDTO(VenteHuilePompiste venteHuilePompiste);
    List<VenteHuilePompisteDTO> fromVenteHuileDTO(List<VenteHuilePompiste> venteHuilePompiste);

}
