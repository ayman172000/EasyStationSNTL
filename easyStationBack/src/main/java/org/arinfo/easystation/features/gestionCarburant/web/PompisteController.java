package org.arinfo.easystation.features.gestionCarburant.web;

import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.PompisteDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SaveCarburantRequest;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/pompistes")
@CrossOrigin("*")
public class PompisteController {
    private final GestionCarburantService service;
    @PostMapping()
    public PompisteDTO savePompiste(@RequestBody PompisteDTO pompisteDTO) throws GestionCarburantException, HRException {
        return service.savePompiste(pompisteDTO);
    }

    @GetMapping()
    public List<PompisteDTO> getAllPompiste()
    {
        return service.getListPompistes();
    }

    @GetMapping("{id}")
    public PompisteDTO getPompiste(@PathVariable(name = "id") Long pompisteId) throws GestionCarburantException {
        return service.getPompiste(pompisteId);
    }

    @PutMapping("{id}")
    public PompisteDTO updatePompiste(@PathVariable(name = "id") Long pompisteId,@RequestBody PompisteDTO pompisteDTO) throws GestionCarburantException {
        pompisteDTO.setId(pompisteId);
        return service.updatePompiste(pompisteDTO);
    }
}
