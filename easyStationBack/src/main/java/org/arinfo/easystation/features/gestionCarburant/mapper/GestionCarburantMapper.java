package org.arinfo.easystation.features.gestionCarburant.mapper;


import org.arinfo.easystation.features.gestionCarburant.dto.*;
import org.arinfo.easystation.features.gestionCarburant.entities.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GestionCarburantMapper {
    GestionCarburantMapper INSTANCE = Mappers.getMapper( GestionCarburantMapper.class );

    ReservoirDTO fromReservoirToReservoirDTO(Reservoir reservoir);
    List<ReservoirDTO> fromReservoirToReservoirDTO(List<Reservoir> reservoir);
    Reservoir fromReservoirDTOToReservoir(ReservoirDTO reservoirDTO);
    List<Reservoir> fromReservoirDTOToReservoir(List<ReservoirDTO> reservoirDTO);

    Carburant fromCarburantDTOToCarburant(CarburantDTO carburantDTO);
    List<Carburant> fromCarburantDTOToCarburant(List<CarburantDTO> carburantDTO);
    CarburantDTO fromCarburantToCarburantDTO(Carburant carburant);
    List<CarburantDTO> fromCarburantToCarburantDTO(List<Carburant> carburant);

    Pompe fromPompeDtoToPompe(PompeDTO pompeDTO);
    List<Pompe> fromPompeDtoToPompe(List<PompeDTO> pompeDTO);

    PompeDTO fromPompeToPompeDto(Pompe pompe);
    List<PompeDTO> fromPompeToPompeDto(List<Pompe> pompe);

    Pompiste fromPompisteDtoToPompiste(PompisteDTO pompisteDTO);
    List<Pompiste> fromPompisteDtoToPompiste(List<PompisteDTO> pompisteDTO);
    PompisteDTO fromPompisteToPompisteDto(Pompiste pompiste);
    List<PompisteDTO> fromPompisteToPompisteDto(List<Pompiste> pompiste);

    SortiePompe fromSortiPompeDTO(SortiePompeDTO sortiePompeDTO);
    List<SortiePompe> fromSortiPompeDTO(List<SortiePompeDTO> sortiePompeDTO);
    SortiePompeDTO fromSortiPompe(SortiePompe sortiePompe);
    List<SortiePompeDTO> fromSortiPompe(List<SortiePompe> sortiePompe);

    BilanEnMatiere fromBIlanDTO(BilanEnMatiereDTO bilanEnMatiereDTO);
    List<BilanEnMatiere> fromBIlanDTO(List<BilanEnMatiereDTO> bilanEnMatiereDTO);
    BilanEnMatiereDTO fromBIlan(BilanEnMatiere bilanEnMatiere);
    List<BilanEnMatiereDTO> fromBIlan(List<BilanEnMatiere> bilanEnMatiere);

}
