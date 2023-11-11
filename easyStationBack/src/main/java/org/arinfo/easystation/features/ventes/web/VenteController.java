package org.arinfo.easystation.features.ventes.web;

import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.core.dto.CaisseDTO;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.PompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.SortiePompeDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.ventes.dto.request.FicheVenteReq;
import org.arinfo.easystation.features.ventes.dto.request.ReglementCaisseReq;
import org.arinfo.easystation.features.ventes.dto.response.FicheVenteResponse;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.arinfo.easystation.features.ventes.exceptions.VenteException;
import org.arinfo.easystation.features.ventes.service.VenteService;
import org.arinfo.easystation.features.ventes.service.impl.VenteServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class VenteController {
    VenteService venteJour;

    @Transactional
    @PostMapping("/ficheVente")
    public FicheVenteJourDTO initialFiche(@RequestBody FicheVenteReq req) throws VenteException {
            FicheVenteJourDTO ficheVenteJourDTO;
            ficheVenteJourDTO = venteJour.saveFiche(req);
            FicheVenteJourDTO venteJourDTO = venteJour.calculeFiche(ficheVenteJourDTO);
            return venteJourDTO;
    }

    @GetMapping("/ficheVente")
    public List<FicheVenteJourDTO> getAll()
    {
        return venteJour.getAll();
    }

    @GetMapping("/ficheVente/{id}")
    public FicheVenteResponse getFiche(@PathVariable(name = "id") String id) throws VenteException {
        return venteJour.getFiche(id);
    }

    @GetMapping("/ficheVente/SortiePompeIndexer")
    public List<SortiePompeDTO> getAllSPByIndexer()
    {
        return venteJour.getAllByIndexer();
    }

    @GetMapping("/ficheVente/OperationServiceIndexer")
    public List<OperationServiceDTO> getAllOSyIndexer()
    {
        return venteJour.getAllOperationServiceByIndexer();
    }

    @GetMapping("/ficheVente/OperationClinetIndexer")
    public List<OperationCompte> getAllOCByIndexer()
    {
        return venteJour.getAllOperationCompteByIndexer();
    }

    @GetMapping("/ficheVente/OperationFromCarburant")
    public List<OperationCompteDTO> allOperationFromCarburant()
    {
        return this.venteJour.findAllOperationByIndexerAndFromWhat(FromOperation.From_Carburant,false);
    }

    @GetMapping("/ficheVente/OperationFromService")
    public List<OperationCompteDTO> allOperationFromService()
    {
        return this.venteJour.findAllOperationByIndexerAndFromWhat(FromOperation.From_Operation_Service,false);
    }

    @GetMapping("/allPompeByIndexer")
    public List<PompeDTO> getAllPompeByIndexer()
    {
        return venteJour.getAllPompeByIndexer();
    }


    @PutMapping("/ficheVente/caisse")
    public CaisseDTO reglerCaisse(@RequestBody ReglementCaisseReq req) throws  VenteException {
        return venteJour.reglerCaisse(req);
    }
}
