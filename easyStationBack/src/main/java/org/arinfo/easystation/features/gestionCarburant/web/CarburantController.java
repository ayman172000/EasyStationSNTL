package org.arinfo.easystation.features.gestionCarburant.web;

import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.ChangementPrixCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.ChangementPrixCarburantRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SaveCarburantRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.response.CarburantPaginationDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.response.ChangementPrixCarburantResponse;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/carburants")
@CrossOrigin("*")
public class CarburantController {
    private final GestionCarburantService service;

    @PostMapping()
    public CarburantDTO saveCarburant(@RequestBody SaveCarburantRequest saveCarburantRequest) throws GestionCarburantException {
        return service.saveCarburant(saveCarburantRequest);
    }

    @GetMapping ("/search")
    public CarburantPaginationDTO searchCarburant(@RequestParam(name = "page",defaultValue = "0") int page,
                                                  @RequestParam(name = "size",defaultValue = "5") int size,
                                                  @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                                  @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                                  @RequestParam(name = "nom",defaultValue = "") String nom,
                                                  @RequestParam(name = "cout",required = false) Double cout,
                                                  @RequestParam(name = "prix",required = false) Double prix,
                                                  @RequestParam(name = "ref",defaultValue = "") String ref)
    {
        SearchCarburantDTO request=new SearchCarburantDTO();
        request.setCout(cout!=null?cout:null);
        request.setPrix(prix!=null?prix:null);
        request.setRef(ref!=null?"%"+ref+"%":null);
        request.setNom(nom!=null?"%"+nom+"%":null);
        return service.getListCarburant(page,size,sortDirection,sortBy,request);
    }

    @GetMapping()
    public List<CarburantDTO> getAllCarburant()
    {
        return service.getAllCarburant();
    }


    @GetMapping("/{id}")
    public CarburantDTO getCarburantById(@PathVariable(name = "id") Long id) throws GestionCarburantException {
        return  service.getCarburant(id);
    }

    @PutMapping("/{id}")
    public CarburantDTO updateCarburant(@PathVariable(name = "id") Long id,@RequestBody CarburantDTO carburantDTO) throws GestionCarburantException {
        carburantDTO.setIdProduit(id);
        return service.updateCarburant(carburantDTO);
    }

    @PostMapping("changementPrix")
    public ChangementPrixCarburantDTO saveChangement(@RequestBody ChangementPrixCarburantRequest request) throws GestionCarburantException {

        return service.saveChangement(request.getCarburantId(),request.getPrice());
    }

    @GetMapping("changementPrix")
    public List<ChangementPrixCarburantResponse> getAllCahngement()
    {
        return service.getAllChangementPrix();
    }

    @DeleteMapping("{id}")
    public void deleteCarburant(@PathVariable(name = "id")Long id) throws GestionCarburantException {
        service.deleteCarburant(id);
    }
}
