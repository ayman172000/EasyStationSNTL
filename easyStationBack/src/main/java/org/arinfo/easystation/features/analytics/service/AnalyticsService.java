package org.arinfo.easystation.features.analytics.service;

import org.arinfo.easystation.features.analytics.dto.response.*;
import org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee;
import org.arinfo.easystation.features.ventes.enums.FromOperation;

import java.util.Date;
import java.util.List;

public interface AnalyticsService {
    List<VenteCarburantAnalytics> getVenteCarburantAnalytics(Date from,Date to);
    List<VenteServiceAnalytics> getVenteServiceAnalytics(Date from, Date to);
    List<PaiementTypeAnalytics> getPaiementTypeAnalytics(FromOperation fw, Date from, Date to);

    List<VenteCarburantByPompe> getVenteCarburantByPompes(Date from, Date to);

    double stockCarburantEnChifre();

    double stockHuilePieceEnChifre();

    List<VenteByEmployee> getVenteByEmployee(FromOperation fw, Date from, Date to);

    List<VenteCarburantByCarburantType> getVenteCarburantAnalyticsByType(Date from, Date to);

    List<CarburantReptureResponse> getCarburantRepture();

    List<CompteClientPlafon> getPlafonClientAnalytics();

    Long getCommandeEnCoursCount();

    List<SortiePompeByPompe> getSortiePompeByPompeAnalytics(Date from, Date to);

    List<CommandeByType> getCommandeByType(Date from, Date to);

    Double situationFournisseurAnalytics();

    Double getSumClientDebiteur();

    Double getSumClientCriditeur();
}
