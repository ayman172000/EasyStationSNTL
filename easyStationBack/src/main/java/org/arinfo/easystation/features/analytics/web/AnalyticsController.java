package org.arinfo.easystation.features.analytics.web;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.analytics.dto.response.*;
import org.arinfo.easystation.features.analytics.service.AnalyticsService;
import org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@AllArgsConstructor
@Slf4j
@RestController
@RequestMapping("analytics")
@CrossOrigin("*")
public class AnalyticsController {
    private AnalyticsService service;

    @GetMapping("/stock/carburant")
    Double getStockCarburantChifre()
    {
        return service.stockCarburantEnChifre();
    }

    @GetMapping("/stock/pieces-huile")
    Double getStockPiecesChifreChifre()
    {
        return service.stockHuilePieceEnChifre();
    }
    @GetMapping("/vente/carburant")
    List<VenteCarburantAnalytics> getVenteCarburantAnalytics(
            @RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to)
    {
        return service.getVenteCarburantAnalytics(from,to);
    }
    @GetMapping("/vente/carburant/type")
    List<VenteCarburantByCarburantType> getVenteCarburantAnalyticsByType(
            @RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to)
    {
        return service.getVenteCarburantAnalyticsByType(from,to);
    }

    @GetMapping("/vente/carburant/by-pompe")
    List<VenteCarburantByPompe> getVenteCarburanByPompetAnalytics(
            @RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date from,
            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date to)
    {
        return service.getVenteCarburantByPompes(from,to);
    }

    @GetMapping("/vente/service")
    List<VenteServiceAnalytics> getVenteServiceAnalytics(
            @RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to)
    {
        return service.getVenteServiceAnalytics(from,to);
    }

    @GetMapping("/vente/type-paiement")
    List<PaiementTypeAnalytics> getPaiementTypeAnalytics(
            @RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to,
            @RequestParam(value = "fw",required = false,defaultValue = "From_Carburant") FromOperation fw)
    {
        return service.getPaiementTypeAnalytics(fw,from,to);
    }

    @GetMapping("/vente/employee")
    List<VenteByEmployee> getVenteByEmployee(
            @RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to,
            @RequestParam(value = "fw",required = false,defaultValue = "From_Carburant") FromOperation fw)
    {
        List<VenteByEmployee> venteByEmployee = service.getVenteByEmployee(fw, from, to);
        return venteByEmployee;
    }


    @GetMapping("/carburant/repture")
    List<CarburantReptureResponse> getCarburantResponse()
    {
        return service.getCarburantRepture();
    }

    @GetMapping("/clients/plafon")
    List<CompteClientPlafon> getPlafonClientAnalytics()
    {
        return service.getPlafonClientAnalytics();
    }

    @GetMapping("/clients/debiteur")
    Double getSumClientDebiteur()
    {
        return service.getSumClientDebiteur();
    }

    @GetMapping("/clients/criditeur")
    Double getSumClientCriditeur()
    {
        return service.getSumClientCriditeur();
    }

    @GetMapping("/commande/count")
    Long getCountCommandeEnCours()
    {
        return service.getCommandeEnCoursCount();
    }

    @GetMapping("sortie-pompe/pompes")
    List<SortiePompeByPompe> getSortiePompeByPompeAnalytics(@RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
                                                            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to)
    {
        return service.getSortiePompeByPompeAnalytics(from,to);
    }

    @GetMapping("commande/type")
    List<CommandeByType> getCommandeByType(@RequestParam(value = "from",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date from,
                                                            @RequestParam(value = "to",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date to)
    {
        return service.getCommandeByType(from,to);
    }

    @GetMapping("situation/fournisseur")
    Double getSituationFournisseur()
    {
        return service.situationFournisseurAnalytics();
    }
}
