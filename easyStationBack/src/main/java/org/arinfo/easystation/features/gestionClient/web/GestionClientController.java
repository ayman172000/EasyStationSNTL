package org.arinfo.easystation.features.gestionClient.web;


import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.analytics.dto.request.ClientRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SearchClientRequest;
import org.arinfo.easystation.features.gestionClient.dto.ClientDTO;
import org.arinfo.easystation.features.gestionClient.dto.CompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.VoitureDTO;
import org.arinfo.easystation.features.gestionClient.dto.request.AccountRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.CreditDebitRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.SearchVoitureRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.VoitureRequest;
import org.arinfo.easystation.features.gestionClient.dto.response.ClientPagination;
import org.arinfo.easystation.features.gestionClient.dto.response.VoiturePagination;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.RaisonSociale;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionClient.services.GestionClient;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.arinfo.easystation.utils.ObjectPagination;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("easy-station/clients")
@CrossOrigin("*")
public class GestionClientController {
    private final GestionClient service;
    @GetMapping("{clientId}")
    public ClientDTO getClient(@PathVariable(name = "clientId") Long clientId) throws GestionServicesAutoException, GestionClientException {
        return service.getClient(clientId);
    }

    @GetMapping("/search")
    public ClientPagination getListClients(@RequestParam(name = "page",defaultValue = "0") int page,
                                           @RequestParam(name = "size",defaultValue = "5") int size,
                                           @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                           @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                           @RequestParam(name = "ice",required = false) String ice,
                                           @RequestParam(name = "email",required = false) String email,
                                           @RequestParam(name = "nom",required = false) String nom,
                                           @RequestParam(name = "raisonSocial",required = false) String raisonSocial,
                                           @RequestParam(name = "repSte",required = false) String repSte,
                                           @RequestParam(name = "telRepSte",required = false) String telRepSte
    )
    {
        SearchClientRequest request=new SearchClientRequest();
        request.setIce(ice!=null?"%"+ice+"%":null);
        request.setNomComplet(nom!=null?"%"+nom+"%":null);
        request.setAddresseMail(email!=null?"%"+email+"%":null);
        request.setTelrepresentant(telRepSte!=null?"%"+telRepSte+"%":null);
        request.setRaisonSocial(raisonSocial!=""? RaisonSociale.valueOf(raisonSocial):null);
        request.setRepresentantSte(repSte!=null?"%"+repSte+"%":null);
        return service.searchClient(page,size,sortDirection,sortBy,request);
    }

    @GetMapping()
    public List<ClientDTO> getListClients()
    {
        return service.getListClient();
    }

    @PostMapping()
    public ClientDTO saveClient(@RequestBody ClientRequest clientRequest)
    {
        return service.saveClient(clientRequest);
    }

    @PutMapping("{clientId}")
    public ClientDTO updateClient(@RequestBody ClientDTO clientDTO,
                                  @PathVariable(name = "clientId") Long clientId) throws GestionServicesAutoException, GestionClientException {
        service.getClient(clientId);
        clientDTO.setClientId(clientId);
        return service.updateClient(clientDTO);
    }

    @DeleteMapping("{clientId}")
    public void deleteClient(@PathVariable(name = "clientId") Long clientId) throws GestionServicesAutoException, GestionClientException {
        service.deleteClient(clientId);
    }
    //Client

    @GetMapping("/accounts/{accountId}")
    public CompteDTO getBankAccount(@PathVariable(name = "accountId") Long AccountId) throws GestionServicesAutoException, GestionClientException {
        return service.getAccount(AccountId);
    }

    @DeleteMapping("/accounts/{id}")
    public void deleteAccount(@PathVariable(name = "id") Long accountdId) throws GestionServicesAutoException, GestionClientException {
        this.service.deleteAccount(accountdId);
    }

    @GetMapping("/accounts")
    public List<CompteDTO> getListAccounts()
    {
        return service.getListAccounts();
    }

    @GetMapping("/accounts/Client/{clientId}")
    public List<CompteDTO> getClientAccount(@PathVariable(name = "clientId") Long clientId) throws GestionServicesAutoException, GestionClientException {
        return service.getClientAccount(clientId);
    }

    @PostMapping("/accounts")
    public CompteDTO saveAccount(@RequestBody AccountRequest request) throws GestionServicesAutoException, GestionClientException {
        return service.saveAccount(request.getClientId(),request.getPlafon());
    }

    @PutMapping("/accounts/{accountsId}")
    public CompteDTO updateCompte(@PathVariable(name = "accountsId") Long accountId,
                                  @RequestBody CompteDTO compteDTO) throws GestionServicesAutoException, GestionClientException {
        service.getAccount(accountId);
        compteDTO.setCompteId(accountId);
        return service.updateAccount(compteDTO);
    }

    //operationCompte
    @GetMapping("/operation/{compteId}/history")
    public List<OperationCompteDTO> getHistory(@PathVariable(name = "compteId") Long compteId) throws GestionServicesAutoException, GestionClientException {
        return service.getHistory(compteId);
    }

    @PostMapping("/operation/debit")
    public OperationCompteDTO debit(@RequestBody CreditDebitRequest request) throws GestionServicesAutoException, GestionClientException {
        return service.debit(request.getCompteId(), request.getEmployeId(), request.getMontant(),request.getDescription(), request.getFromWhat(),request.getTypePaiement());
    }

    @PostMapping("/operation/credit")
    public OperationCompteDTO credit(@RequestBody CreditDebitRequest request) throws GestionServicesAutoException, GestionClientException {
        return service.credit(request.getCompteId(), request.getEmployeId(), request.getMontant(),request.getDescription(),request.getFromWhat(),request.getTypePaiement());
    }


    //operationCompte

    @GetMapping("/operationCarburantNonIndexe")
    public List<OperationCompteDTO> findAllOperationServiceByIndexerAndFromWhat()
    {
        List<OperationCompteDTO> allOperationServiceByIndexerAndFromWhat = service.findAllOperationServiceByIndexerAndFromWhat(FromOperation.From_Carburant,
                false);
        return allOperationServiceByIndexerAndFromWhat;
    }

    @GetMapping("/etatCompte/{id}/{d1}/{d2}")
    public List<OperationCompteDTO> getEtatCompte(@PathVariable(name = "id") Long compteId
            ,@PathVariable(name = "d1") String d1
            , @PathVariable(name = "d2")String d2) throws ParseException, GestionServicesAutoException, GestionClientException {
        Date date1 = new SimpleDateFormat("yyyy-MM-dd")
                .parse(d1);
        Date date2 = new SimpleDateFormat("yyyy-MM-dd")
                .parse(d2);
        return service.getEtatCompteByIntervale(compteId,date1,date2);
    }

    //voiture
    @GetMapping("/voiture/{id}")
    public VoitureDTO getVoiture(@PathVariable(name = "id") long voitureId) throws GestionServicesAutoException, GestionClientException {
        return service.getVoiture(voitureId);
    }

    @GetMapping("/voiture")
    public List<VoitureDTO> getAllVoiture()
    {
        return service.getAllVoiture();
    }
    @GetMapping("/search/voiture")
    public VoiturePagination searchVoiture(@RequestParam(name = "page",defaultValue = "0") int page,
                                           @RequestParam(name = "size",defaultValue = "5") int size,
                                           @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
                                           @RequestParam(name = "sortby",defaultValue = "") String sortBy,
                                           @RequestParam(name = "carburant",required = false) String carburant,
                                           @RequestParam(name = "contourKilometrage",required = false) Long contourKilometrage,
                                           @RequestParam(name = "matricule",required = false) String matricule,
                                           @RequestParam(name = "model",required = false) String model,
                                           @RequestParam(name = "numeroChassis",required = false) String numeroChassis)
    {
        SearchVoitureRequest request=new SearchVoitureRequest();
        request.setCarburant(carburant!=null?"%"+carburant+"%":null);
        request.setMatricule(matricule!=null?"%"+matricule+"%":null);
        request.setModel(matricule!=null?"%"+model+"%":null);
        request.setNumeroChassis(numeroChassis!=null?"%"+numeroChassis+"%":null);
        request.setContourKilometrage(contourKilometrage!=null?contourKilometrage:null);
        return service.searchVoiture(page,size,sortDirection,sortBy,request);
    }

    @GetMapping("/voiture/client/{id}")
    public VoiturePagination getAllVoitureByClient(
            @RequestParam(name = "page",defaultValue = "0") int page,
            @RequestParam(name = "size",defaultValue = "5") int size,
            @RequestParam(name = "sort",defaultValue = "DESC") String sortDirection,
            @RequestParam(name = "sortby",defaultValue = "") String sortBy
            ,@PathVariable(name = "id") long clientId) throws GestionServicesAutoException, GestionClientException {
        return service.getAllVoitureByClient(page,size,sortDirection,sortBy,clientId);
    }
    @GetMapping("/voitures/client/{id}")
    public List<VoitureDTO> getAllVoitureByClient(@PathVariable(name = "id") long clientId) throws GestionServicesAutoException, GestionClientException {
        return service.getAllVoitureByClient(0,100,"ASC","matricule",clientId).getContent();
    }

    @DeleteMapping("/voiture/{id}")
    public void deleteVoiture(@PathVariable(name = "id") long voitureId) throws GestionServicesAutoException, GestionClientException {
        service.deleteVoiture(voitureId);
    }

    @PostMapping("/voiture")
    public VoitureDTO saveVoiture(@RequestBody VoitureRequest request) throws GestionServicesAutoException, GestionClientException {
        return service.saveVoiture(request);
    }

    @PutMapping("/voiture/{id}")
    public VoitureDTO updateVoiture(@PathVariable(name = "id") long voitureId,
                                    @RequestBody VoitureRequest voitureDTO) throws GestionClientException {
        return service.updateVoiture(voitureId,voitureDTO);
    }
    //voiture
}
