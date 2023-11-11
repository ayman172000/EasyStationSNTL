package org.arinfo.easystation.features.gestionCarburant.web;


import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.BilanEnMatiereDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.ReservoirDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.bilanEnMatier.BilanEnMatiereRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest.SaveReservoirRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest.UpdateReservoirRequest;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/reservoirs")
@CrossOrigin("*")
public class ReservoirController {
    private final GestionCarburantService service;

    @PostMapping()
    public ReservoirDTO saveReservoir(@RequestBody SaveReservoirRequest request) throws GestionCarburantException {
        return service.saveReservoir(request);
    }

    @GetMapping()
    public List<ReservoirDTO> getAllReservoir()
    {
        return service.getAllReservoir();
    }

    @GetMapping("/{id}")
    public ReservoirDTO getReservoirById(@PathVariable(name = "id")Long id) throws GestionCarburantException {
        return service.getReservoirById(id);
    }

    @GetMapping("/carburant/{id}")
    public List<ReservoirDTO> getReservoirBycarburantId(@PathVariable(name = "id")Long id) throws GestionCarburantException {
        return service.getAllReservoirByCarburant(id);
    }
    @PutMapping("/{id}")
    public ReservoirDTO updateReservoir(@PathVariable(name = "id")Long id,@RequestBody UpdateReservoirRequest request) throws GestionCarburantException {
        //request.(id);
        return service.updateReservoir(request);
    }

    @DeleteMapping("/{id}")
    public void deleteMapping(@PathVariable(name = "id")Long id) throws GestionCarburantException {
        service.deleteReservoir(id);
    }

    @PostMapping("/bilan-en-matiere")
    BilanEnMatiereDTO saveBilan(@RequestBody BilanEnMatiereRequest request) throws GestionCarburantException {
        return service.saveBilan(request.getReservoirId(),
                request.getQuantiteReel(),
                request.getQuantiteTheorique());
    }
}
