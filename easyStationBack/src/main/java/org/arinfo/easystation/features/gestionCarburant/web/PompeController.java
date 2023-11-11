package org.arinfo.easystation.features.gestionCarburant.web;


import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.PompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SavePompeRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.response.PompePaginationDTO;
import org.arinfo.easystation.features.gestionCarburant.enums.TypeCarburant;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("easy-station/pompes")
@CrossOrigin("*")
public class PompeController {

    private final GestionCarburantService service;
    @DeleteMapping("/{id}")
    public void deletePompe(@PathVariable(name = "id") Long pompeId) throws GestionCarburantException {
        service.deletePompe(pompeId);
    }


    @PutMapping("/{id}")
    public PompeDTO updatePompe(@RequestBody PompeDTO pompeDTO,
                                @PathVariable(name = "id")long pompeId) throws GestionCarburantException {
        pompeDTO.setPompeId(pompeId);
        return service.updatePompe(pompeDTO);
    }
    @PostMapping()
    public PompeDTO savePompe(@RequestBody SavePompeRequest request)
            throws GestionCarburantException {
        return service.savePompe(request.getNom(),request.getIndice(),request.getIndiceMecanique(),request.isMelange(),request.getReservoirId());
    }

    @GetMapping("/search")
    public PompePaginationDTO getAllPompe(@RequestParam(name = "page",defaultValue = "0") int page,
                                          @RequestParam(name = "size",defaultValue = "5") int size,
                                          @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                          @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                          @RequestParam(name = "carburant",required = false) String carburant,
                                          @RequestParam(name = "nom",required = false) String nom,
                                          @RequestParam(name = "reservoir",required = false) String reservoir,
                                          @RequestParam(name = "indice",required = false) Double indice,
                                          @RequestParam(name = "melage",required = false) Boolean melange
                                          )
    {

        SearchPompeDTO searchPompeDTO=new SearchPompeDTO();
        searchPompeDTO.setCarburant(carburant!=""? TypeCarburant.valueOf(carburant) :null);
        searchPompeDTO.setNom(nom!=null?"%"+nom+"%":null);
        searchPompeDTO.setReservoir(reservoir!=null?"%"+reservoir+"%":null);
        searchPompeDTO.setIndice(indice!=null?indice:null);
        searchPompeDTO.setMelange(melange!=null?melange:null);
        return service.getListPompe(page,size,sortDirection,sortBy,searchPompeDTO);
    }

    @GetMapping("/{pompeId}")
    public PompeDTO getPompe(@PathVariable(name = "pompeId") Long pompeId) throws GestionCarburantException {
        return service.getPompe(pompeId);
    }

    @GetMapping()
    public List<PompeDTO> getAllPompe()
    {
        return service.getAllPompe();
    }
}
