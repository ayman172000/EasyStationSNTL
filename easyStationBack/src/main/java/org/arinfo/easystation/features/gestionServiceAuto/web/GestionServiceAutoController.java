package org.arinfo.easystation.features.gestionServiceAuto.web;

import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.gestionClient.dto.DetailsDevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.DetailsFactureDTO;
import org.arinfo.easystation.features.gestionClient.dto.DevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.FactureDTO;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionServiceAuto.dto.DetailsOperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperateurDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.*;
import org.arinfo.easystation.features.gestionServiceAuto.enums.EtatOperation;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.gestionServiceAuto.services.GestionAutoService;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.utils.ObjectPagination;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/service-auto")
@CrossOrigin("*")
public class GestionServiceAutoController {

    private final GestionAutoService service;
    //operateur
    @PostMapping("/operateur")
    public OperateurDTO saveOperateur(@RequestBody OperateurDTO operateurDTO) throws GestionServicesAutoException, HRException {
        return service.saveOperateur(operateurDTO);
    }
    @PostMapping("/operateur/{id}")
    public OperateurDTO updateOperateur(@RequestBody OperateurDTO operateurDTO,
                                        @PathVariable(name = "id") Long id)
    {
        operateurDTO.setId(id);
        return service.updateOperateur(operateurDTO);
    }
    @DeleteMapping("/operateur/{id}")
    public void deleteOperateur(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        service.deleteOperateur(id);
    }

    @GetMapping("/operateur/{id}")
    public OperateurDTO getOperateur(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        return service.getOperateur(id);
    }

    @GetMapping("/operateur")
    public List<OperateurDTO> getAllOperateur()
    {
        List<OperateurDTO> list=new ArrayList<>();
        for (OperateurDTO op:service.getAllOperateur()) {
            if(op!=null)
                list.add(op);
        }
        return list;
    }
    @PutMapping("/operateur/{id}")
    public OperateurDTO updateOperateur(@PathVariable(name = "id")Long id,
                                        @RequestBody OperateurDTO operateurDTO)
    {
        operateurDTO.setId(id);
        return this.service.updateOperateur(operateurDTO);
    }
    //operateur

    //operationService

    @GetMapping("operations/search")
    public ObjectPagination<OperationServiceDTO> searchOperations(@RequestParam(name = "page",defaultValue = "0") int page,
                                                                  @RequestParam(name = "size",defaultValue = "5") int size,
                                                                  @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                                                  @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                                                  @RequestParam(name = "date",required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date,
                                                                  @RequestParam(name = "client",required = false)String client,
                                                                  @RequestParam(name = "voiture",required = false)String voiture,
                                                                  @RequestParam(name = "operateur",required = false)String operateur,
                                                                  @RequestParam(name = "status",required = false)String status)
    {
        SearchOperationServiceRequest request=new SearchOperationServiceRequest();
        request.setOperateur(operateur!=null?"%"+operateur+"%":null);
        request.setClient(client!=null?"%"+client+"%":null);
        request.setVoiture(voiture!=null?"%"+voiture+"%":null);
        request.setDate(date!=null?date:null);
        request.setStatus(status!=""? EtatOperation.valueOf(status):null);
        return service.searchOperations(page,size,sortDirection,sortBy,request);
    }

    @PostMapping("/operation")
    public OperationServiceDTO initialOperation(@RequestBody OperationServiceRequest request) throws GestionServicesAutoException {
        return service.initilialiserOperation(request.getOperateurId(),request.getClientId(),request.getVoitureId());
    }

    @PutMapping("/operation/{id}")
    public OperationServiceDTO updateOperation(@RequestBody OperationServiceDTO operationServiceDTO,
                                               @PathVariable(name = "id") Long id)
    {
        operationServiceDTO.setOperationServiceId(id);
        return service.updateOperation(operationServiceDTO);
    }

    @PutMapping("/operation/cloture/{id}")
    public void clotureOperation(@PathVariable(name = "id") Long id,@RequestBody ReglerOperationRequest request)
            throws GestionServicesAutoException, GestionClientException {
        service.cloturerOperation(id, TypePaiement.valueOf(request.getTypePaiement()), request.getCompteId());
    }
    @DeleteMapping("/operation/{id}")
    public void deleteOperation (@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        service.deleteOperation(id);
    }

    @GetMapping("/operation/{id}")
    public OperationServiceDTO getOperation(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        return service.getOperation(id);
    }

    @GetMapping("/operation")
    public List<OperationServiceDTO> getAllOperations()
    {
        return service.getAllOperations();
    }

    @GetMapping("/operation/voiture/{id}")
    public ObjectPagination<OperationServiceDTO> getAllOperationByVoiture(@PathVariable(name = "id") long voitureId,
                                                                          @RequestParam(name = "page",defaultValue = "0") int page,
                                                                          @RequestParam(name = "size",defaultValue = "5") int size,
                                                                          @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                                                          @RequestParam(name = "sortby",defaultValue = "") String sortBy) throws GestionServicesAutoException {
        return this.service.getAllOperationByVoiture(voitureId,page,size,sortDirection,sortBy);
    }
    //operationService


    //detailsOperations

    @GetMapping("/operation/details/{id}")
    public List<DetailsOperationServiceDTO> getDetailsOperationService(@PathVariable(name = "id") Long operationId) throws GestionServicesAutoException {
        return service.getDetailsOperationService(operationId);
    }

    @PostMapping("/operation/details")
    public DetailsOperationServiceDTO insertLigneService(@RequestBody LigneServiceRequest request) throws GestionServicesAutoException {
        return service.insertLigneService(request.getOperationId(), request.getProductId(),request.getQte(),request.getRemise(),request.getDepotId());
    }

    @DeleteMapping("/operation/details/{id}")
    public void deleteLigneService(@PathVariable(name = "id") Long operationId,
                                   @RequestParam(name = "productId",defaultValue = "0") Long productId,
                                   @RequestParam(name = "depotId",defaultValue = "0") Long depotId,
                                   @RequestParam(name = "qte",defaultValue = "0")  Long qte ) throws GestionServicesAutoException {
        this.service.deleteLigneService(operationId,productId,qte,depotId);
    }

    @PostMapping("/service/details")
    public DetailsOperationServiceDTO insertServiceToLigneService(@RequestBody ServiceToLigneService request) throws GestionServicesAutoException {
        return service.insertServiceToLigneService(request.getOperationId(), request.getProductId(),request.getQte(),request.getRemise());
    }

    @DeleteMapping("/service/details/{id}")
    public void deleteServiceToLigneService(@PathVariable(name = "id")Long operationId) throws GestionServicesAutoException {
        service.deleteServiceFromLigneService(operationId);
    }


    @PutMapping("/details/{id}")
    public DetailsOperationServiceDTO updateLigne(@RequestBody DetailsOperationServiceDTO detailsOperationServiceDTO,
                                                  @PathVariable(name = "id") Long operationId)
    {
        detailsOperationServiceDTO.setDetailsOperationServiceId(operationId);
        return service.updateLigneService(detailsOperationServiceDTO);
    }
    //detailsOperations

    //devis
    @GetMapping("/devis/{id}")
    public DevisDTO getDevis(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        return service.getDevis(id);
    }
    @GetMapping("/devis")
    public ObjectPagination<DevisDTO> getAllDevis(@RequestParam(name = "page", defaultValue = "0") int page,
                                                  @RequestParam(name = "size", defaultValue = "5") int size,
                                                  @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                                  @RequestParam(name = "sortby", defaultValue = "") String sortBy,
                                                  @RequestParam(name = "date", required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date,
                                                  @RequestParam(name = "montant", required = false) Double montant,
                                                  @RequestParam(name = "client", required = false) String client)
    {
        SearchDevisFactureRequest request=new SearchDevisFactureRequest();
        request.setClient(client!=null? "%"+client+"%":null);
        request.setMontant(montant!=null?montant:null);
        request.setDate(date!=null?date:null);
        return service.getAllDevis(page,size,sortBy,sortDirection,request);
    }


    @GetMapping("/devis/details/{id}")
    public List<DetailsDevisDTO> getDetailsDevis(@PathVariable(name = "id") long devisId) throws GestionServicesAutoException {
        return service.getDetailsDevis(devisId);
    }

    @PostMapping("/devis")
    public DevisDTO saveDevis(@RequestBody Long clientId) throws GestionServicesAutoException {
        return service.saveDevis(clientId);
    }

    @PostMapping("/devis/details/{id}")
    public DetailsDevisDTO saveLigneDevis(@RequestBody DetailsDevisRequest request,
                                          @PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        return service.insertLigneToDevis(id,request.getProductId(),request.getQte(),request.getRemise());
    }

    @PutMapping("/devis/details/{id}")
    public DetailsDevisDTO updateLigneDevis(@PathVariable(name = "id") Long id,
                                            @RequestBody DetailsDevisDTO detailsDevisDTO)
    {
        detailsDevisDTO.setDetailsDevisId(id);
        return service.updateLigneDevis(detailsDevisDTO);
    }

    @DeleteMapping("/devis/details/{id}")
    public void deleteLigneDevis(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        service.deleteLigneDevis(id);
    }
    @DeleteMapping("/devis/{id}")
    public void deleteDevis(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        service.deleteDevis(id);
    }
    //devis

    //facture
    @GetMapping("/facture/{id}")
    public FactureDTO getFacture(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        return service.getFacture(id);
    }
    @GetMapping("/facture/details/{id}")
    public List<DetailsFactureDTO> getDetailsFacture(@PathVariable(name = "id") Long id) throws GestionServicesAutoException {
        return service.getDetailsFacture(id);
    }
    @GetMapping("/facture")
    public ObjectPagination<FactureDTO> getAllFacture(@RequestParam(name = "page", defaultValue = "0") int page,
                                                      @RequestParam(name = "size", defaultValue = "5") int size,
                                                      @RequestParam(name = "sort", defaultValue = "DESC") String sortDirection,
                                                      @RequestParam(name = "sortby", defaultValue = "") String sortBy,
                                                      @RequestParam(name = "date", required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date,
                                                      @RequestParam(name = "montant", required = false) Double montant,
                                                      @RequestParam(name = "client", required = false) String client)
    {
        SearchDevisFactureRequest request=new SearchDevisFactureRequest();
        request.setClient(client!=null? "%"+client+"%":null);
        request.setMontant(montant!=null?montant:null);
        request.setDate(date!=null?date:null);
        return service.getAllFacture(page,size,sortBy,sortDirection,request);
    }

    @PostMapping("/facture")
    public FactureDTO saveOperationServiceFacture(@RequestBody Long operationId) throws GestionServicesAutoException {
        return service.saveFactureOperationService(operationId);
    }


    @PostMapping("/carburant/facture")
    public FactureDTO initialFactureCarburant(@RequestBody Long clientId) throws GestionServicesAutoException {

        return service.initialFactureCarburant(clientId);
    }
    @PostMapping("/carburant/facture/details")
    public FactureDTO saveLigneFactureCarburant(@RequestBody LigneFactureCarburantRequest request) throws GestionServicesAutoException {
        return service.saveFactureCarburant(request);
    }

    @GetMapping("/facture/{d1}/{d2}")
    public double getTotalFactureByDates(@PathVariable(name = "d1") String d1,@PathVariable(name = "d2")String d2) throws ParseException {
        Date date1 = new SimpleDateFormat("yyyy-MM-dd").parse(d1);
        Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse(d2);
        return service.getTotalFactureByPeriode(date1,date2);
    }

    @GetMapping("detailsfacture/operation/{id}")
    public List<DetailsFactureDTO> getDetailsFactureByOperation(@PathVariable(name = "id") Long operationId)
    {
        return service.getDetailsFactureByOperation(operationId);
    }

    @GetMapping("facture/operation/{id}")
    public FactureDTO getFactureByOperation(@PathVariable(name = "id") Long operationId) throws GestionServicesAutoException {
        return service.getFactureByOperation(operationId);
    }
    //facture

}
