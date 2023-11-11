package org.arinfo.easystation.features.gestionCarburant.web;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.SortiePompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SortiePompeSearchRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.sortiePompeRequest.SaveSortiePompeRequest;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.utils.ObjectPagination;
import org.arinfo.easystation.utils.services.UtilsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/sortie-pompes")
@CrossOrigin("*")
public class SortiePompeController {
    private final GestionCarburantService service;

    @PostMapping()
    public SortiePompeDTO saveSortie(@RequestBody SaveSortiePompeRequest request) throws GestionCarburantException {
        return service.saveSortiePompeDto(request.getPompeId(),request.getPompisteId(),request.getIndice(),request.getIndiceMeca());
    }

    @GetMapping("/{date}/{pompisteId}")
    public List<SortiePompeDTO> getAllByDateAndPompiste(
            @PathVariable(name = "date") String date,
            @PathVariable(name = "pompisteId") Long pompisteId)
            throws GestionCarburantException, ParseException  {

        Date date1 = new SimpleDateFormat("yyyy-MM-dd")
                .parse(date);
        return service.getSortieByDate(date1,pompisteId);
    }

    @GetMapping()
    public ObjectPagination<SortiePompeDTO> getAll(@RequestParam(name = "page",defaultValue = "0") int page,
                                                   @RequestParam(name = "size",defaultValue = "5") int size,
                                                   @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                                   @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                                   @RequestParam(name = "date",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date,
                                                   @RequestParam(name = "ancienIndex",required = false)  Double ancienIndex,
                                                   @RequestParam(name = "currentIndex",required = false) Double currentIndex,
                                                   @RequestParam(name = "venteEnL",required = false)  Double venteEnL,
                                                   @RequestParam(name = "venteEnDH",required = false) Double venteEnDH,
                                                   @RequestParam(name = "pompeName",required = false) String pompeName,
                                                   @RequestParam(name = "carburantName",required = false) String carburantName,
                                                   @RequestParam(name = "pompisteName",required = false) String pompisteName) throws ParseException {
        SortiePompeSearchRequest req=new SortiePompeSearchRequest();
        req.setPompe(pompeName != null ? "%"+pompeName+"%":null);
        req.setCarburant(carburantName != null ? "%"+carburantName:null);
        req.setPompistes(pompisteName != null ? "%"+pompeName:null);
        req.setLastIndex(ancienIndex != null ? ancienIndex:null);
        req.setDate(date != null ? date:null);
        req.setCurentIndex(currentIndex != null ? currentIndex:null);
        req.setTotalVendueEnDh(venteEnDH != null ? venteEnDH:null);
        req.setTotalVendueEnLitre(venteEnL != null ? venteEnL:null);
        return service.getAllSortiePompe(page,size,sortBy,sortDirection,req);
    }
}


