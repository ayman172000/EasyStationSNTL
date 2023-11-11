package org.arinfo.easystation.features.hr.web;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.hr.dto.CompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.OperationCompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.request.DebitCreditEmployeReq;
import org.arinfo.easystation.features.hr.dto.request.SearchEmployeDTO;
import org.arinfo.easystation.features.hr.dto.response.EmployeePagination;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.features.hr.services.HRService;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/hr")
@CrossOrigin("*")
public class HrController {
    
    private final HRService service;

    @PostMapping("/employees")
    public EmployeeDTO saveEmploye(@RequestBody EmployeeDTO employeeDTO)
    {
        return service.saveEmploye(employeeDTO);
    }

    @GetMapping("/employees/search")
    public EmployeePagination searchEmploye(@RequestParam(name = "page",defaultValue = "0") int page,
                                            @RequestParam(name = "size",defaultValue = "5") int size,
                                            @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                            @RequestParam(name = "sortby",defaultValue = "") String sortBy)
    {
        return this.service.getAllEmploye(page,size,sortDirection,sortBy);
    }

    @PostMapping("/employees/search/pompiste")
    public EmployeePagination searchPompiste(@RequestParam(name = "page",defaultValue = "0") int page,
                                            @RequestParam(name = "size",defaultValue = "5") int size,
                                            @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                            @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                            @RequestBody SearchEmployeDTO searchEmployeDTO)
    {
        return this.service.getAllPompiste(page,size,sortDirection,sortBy,searchEmployeDTO);
    }

    @GetMapping("/employees/search/operateur")
    public EmployeePagination searchOperateur(@RequestParam(name = "page",defaultValue = "0") int page,
                                             @RequestParam(name = "size",defaultValue = "5") int size,
                                             @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                             @RequestParam(name = "sortby",defaultValue = "") String sortBy)
    {
        return this.service.getAllOperateur(page,size,sortDirection,sortBy);
    }

    @PostMapping("/comptes-employes")
    CompteEmployeDTO saveAccountEmploye(@RequestBody long id) throws HRException {
        return service.saveAccountEmploye(id);
    }
    @PostMapping("/comptes-employes/debit")
    OperationCompteEmployeDTO debit(@RequestBody DebitCreditEmployeReq request) throws HRException {
        return  service.debit(request.getMontant(),request.getDescription(),request.getCompteId());
    }
    @PostMapping("/comptes-employes/credit")
    OperationCompteEmployeDTO credit(@RequestBody DebitCreditEmployeReq request) throws  HRException {
        return  service.credit(request.getMontant(),request.getDescription(),request.getCompteId());
    }

    @GetMapping("/comptes-employes/{id}")
    CompteEmployeDTO getCompteEmploye(@PathVariable(name = "id") Long employeId) throws   HRException {
        return service.getCompteEmploye(employeId);
    }
    @GetMapping("/comptes-employes")
    List<CompteEmployeDTO> getAllAccountEmploye()
    {
        return service.getAllAccountEmploye();
    }


    @GetMapping("/employes")
    List<EmployeeDTO> getAllEmploye()
    {
        return service.getAllEmploye();
    }
    //history
    @GetMapping("/employees/comptes/historique/{id}")
    List<OperationCompteEmployeDTO> getHistory(@PathVariable(name = "id") long id) throws  HRException {
        return  this.service.getHistory(id);
    }

    @GetMapping("/comptes-employes/etat/{id}/{debut}/{fin}")
    List<OperationCompteEmployeDTO> getEtat(@PathVariable(name = "id") Long compteId
            ,@PathVariable(name = "debut") String d1
            , @PathVariable(name = "fin")String d2) throws ParseException, HRException {
        Date date1 = new SimpleDateFormat("yyyy-MM-dd")
                .parse(d1);
        Date date2 = new SimpleDateFormat("yyyy-MM-dd")
                .parse(d2);
        return this.service.getEtatCompte(date1,date2,compteId);
    }
}
