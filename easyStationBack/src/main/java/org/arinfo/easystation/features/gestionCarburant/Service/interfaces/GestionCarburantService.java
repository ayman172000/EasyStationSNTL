package org.arinfo.easystation.features.gestionCarburant.Service.interfaces;



import org.arinfo.easystation.features.gestionCarburant.dto.*;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SortiePompeSearchRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SaveCarburantRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest.SaveReservoirRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest.UpdateReservoirRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.response.CarburantPaginationDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.response.ChangementPrixCarburantResponse;
import org.arinfo.easystation.features.gestionCarburant.dto.response.PompePaginationDTO;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.utils.ObjectPagination;

import java.util.Date;
import java.util.List;

public interface GestionCarburantService {
    ReservoirDTO saveReservoir(SaveReservoirRequest request) throws GestionCarburantException;
    List<ReservoirDTO> getAllReservoir();
    ReservoirDTO getReservoirById(Long reservoirId) throws GestionCarburantException;
    List<ReservoirDTO> getAllReservoirByCarburant(Long carburantId) throws GestionCarburantException;
    ReservoirDTO updateReservoir(UpdateReservoirRequest request) throws GestionCarburantException;
    void deleteReservoir(Long reservoirId) throws GestionCarburantException;


   CarburantDTO saveCarburant(SaveCarburantRequest request) throws GestionCarburantException;
   CarburantDTO updateCarburant(CarburantDTO carburantDTO) throws GestionCarburantException;
    CarburantPaginationDTO getListCarburant(int page, int size, String sortDirection, String sortBy, SearchCarburantDTO searchCarburantDTO);
    List<CarburantDTO> getAllCarburant();
   void deleteCarburant(Long carburantId) throws GestionCarburantException;
   CarburantDTO getCarburant(Long carburantId) throws GestionCarburantException;


    PompeDTO savePompe(String nom, double indice , double indiceMecanique, boolean melange, Long reservoirId) throws GestionCarburantException;
    PompeDTO getPompe(Long pompeId) throws GestionCarburantException;
    PompePaginationDTO getListPompe(int page, int size, String sortDirection, String sortBy,SearchPompeDTO searchPompeDTO);
    void deletePompe(Long pompeId) throws GestionCarburantException;
    PompeDTO updatePompe(PompeDTO pompeDTO) throws GestionCarburantException;

    PompisteDTO savePompiste(PompisteDTO pompisteDTO) throws GestionCarburantException, HRException;
    PompisteDTO updatePompiste(PompisteDTO pompisteDTO) throws GestionCarburantException;
    List<PompisteDTO> getListPompistes();
    PompisteDTO getPompiste(Long pompisteId) throws GestionCarburantException;

    List<SortiePompeDTO> getSortieByDate(Date date, Long pompisteId) throws GestionCarburantException;
    ObjectPagination<SortiePompeDTO> getAllSortiePompe(int page, int size, String sortBy, String sortDirection, SortiePompeSearchRequest request);
    SortiePompeDTO saveSortiePompeDto(Long pompeId,
                                      Long pompisteId,
                                      double indice,
                                      double indiceMeca) throws GestionCarburantException;

    BilanEnMatiereDTO saveBilan(Long reservoirId, Double qntReel, Double qntTheorique) throws GestionCarburantException;

    List<PompeDTO> getAllPompe();

    SortiePompeDTO setIndexer(Long ids) throws GestionCarburantException;

    List<SortiePompeDTO> getAllByIndexer();

    ChangementPrixCarburantDTO saveChangement(Long carburantId, double price) throws GestionCarburantException;

    List<ChangementPrixCarburantResponse> getAllChangementPrix();
}
