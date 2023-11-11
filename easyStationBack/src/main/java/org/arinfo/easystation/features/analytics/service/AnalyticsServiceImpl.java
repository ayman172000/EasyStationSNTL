package org.arinfo.easystation.features.analytics.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.analytics.dto.response.*;
import org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee;
import org.arinfo.easystation.features.gestionCarburant.repository.ReservoirRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.SortiePompeRepo;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.gestionClient.respository.CompteRepo;
import org.arinfo.easystation.features.gestionClient.respository.OperationCompteRepo;
import org.arinfo.easystation.features.gestionServiceAuto.respository.OperationServiceRepo;
import org.arinfo.easystation.features.inventaire.entities.OperationFournisseur;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.respository.CommandeRepo;
import org.arinfo.easystation.features.inventaire.respository.OperationFournisseurRepo;
import org.arinfo.easystation.features.inventaire.respository.StockRepo;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@AllArgsConstructor
@Slf4j
@Service
@Transactional
public class AnalyticsServiceImpl implements AnalyticsService {
    private SortiePompeRepo sortiePompeRepo;
    private OperationServiceRepo operationServiceRepo;
    private OperationCompteRepo operationCompteRepo;
    private ReservoirRepo reservoirRepo;
    private StockRepo stockRepo;
    private CompteRepo compteRepo;
    private CommandeRepo commandeRepo;
    private OperationFournisseurRepo operationFournisseurRepo;

    @Override
    public List<VenteCarburantAnalytics> getVenteCarburantAnalytics(Date from, Date to) {
        return sortiePompeRepo.getVenteAnalytics(from,to);
    }

    @Override
    public List<VenteServiceAnalytics> getVenteServiceAnalytics(Date from, Date to) {
        return operationServiceRepo.getVenteServiceAnalytics(from,to);
    }

    @Override
    public List<PaiementTypeAnalytics> getPaiementTypeAnalytics(FromOperation fw, Date from, Date to) {
        return operationCompteRepo.getPaiementTypeAnalytics(fw,from,to);
    }

    @Override
    public List<VenteCarburantByPompe> getVenteCarburantByPompes(Date from, Date to) {
        return sortiePompeRepo.getVenteCarburantByPompe(from,to);
    }

    @Override
    public double stockCarburantEnChifre()
    {
        AtomicReference<Double> ret= new AtomicReference<>((double) 0);
        reservoirRepo.findAll().forEach(data->{
            ret.updateAndGet(v -> new Double((double) (v + data.getQuantiteTheorique() * data.getCarburant().getPrix())));
        });
        return ret.get();
    }


    @Override
    public double stockHuilePieceEnChifre()
    {
       AtomicReference<Double> ret =new AtomicReference<>((double) 0);
        stockRepo.findAll().forEach(data->{
            ret.updateAndGet(v -> new Double((double) (v + data.getQuantite() * data.getProduct().getPrix())));
        });
        return ret.get();
    }

    @Override
    public List<VenteByEmployee> getVenteByEmployee(FromOperation fw, Date from, Date to) {
        if(fw.equals(FromOperation.From_Carburant)) {
            List<VenteByEmployee> venteByPompiste = sortiePompeRepo.getVenteByPompiste(from, to);
            return venteByPompiste;
        } else
            return operationServiceRepo.getVenteByOperateur(from,to);
    }

    @Override
    public List<VenteCarburantByCarburantType> getVenteCarburantAnalyticsByType(Date from, Date to) {
        return sortiePompeRepo.getVenteCarburantAnalyticsByType(from,to);
    }

    @Override
    public List<CarburantReptureResponse> getCarburantRepture() {
        return reservoirRepo.getCarburantEnRepture();
    }

    @Override
    public List<CompteClientPlafon> getPlafonClientAnalytics() {
        return compteRepo.getPlafonAnalytics();
    }

    @Override
    public Long getCommandeEnCoursCount() {
        return commandeRepo.getCommandeEnCoursCount(EtatCommande.EN_COURS);
    }

    @Override
    public List<SortiePompeByPompe> getSortiePompeByPompeAnalytics(Date from, Date to) {
        return sortiePompeRepo.getSortiePompeByPompeAnalytics(from,to);
    }

    @Override
    public List<CommandeByType> getCommandeByType(Date from, Date to) {
        return commandeRepo.getCommandeByTypeCount(from,to);
    }

    @Override
    public Double situationFournisseurAnalytics() {
        double situation = 0;
        for (OperationFournisseur of :operationFournisseurRepo.findAll()) {
            if (of.getType().equals(typeOperationDC.CREDIT))
                situation+=of.getMontant();
            else
                situation-=of.getMontant();
        }
        return situation;
    }

    @Override
    public Double getSumClientDebiteur() {
        return compteRepo.getSumClientDebiteur();
    }

    @Override
    public Double getSumClientCriditeur() {
        return compteRepo.getSumClientCriditeur();
    }
}
