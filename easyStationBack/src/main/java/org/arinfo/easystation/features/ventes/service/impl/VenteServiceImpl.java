package org.arinfo.easystation.features.ventes.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.core.dto.CaisseDTO;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.core.entities.Caisse;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.core.mapper.CoreMapper;
import org.arinfo.easystation.features.core.repository.CaisseRepo;
import org.arinfo.easystation.features.core.repository.EmployeeRepo;
import org.arinfo.easystation.features.core.repository.FicheVenteJourRepo;
import org.arinfo.easystation.features.core.repository.ProduitRepo;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.*;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.features.gestionCarburant.mapper.GestionCarburantMapper;
import org.arinfo.easystation.features.gestionCarburant.repository.PompeRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.SortiePompeRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.VenteCarburantDirectRepo;
import org.arinfo.easystation.features.gestionClient.dto.CompteDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.gestionClient.exceptions.GestionClientException;
import org.arinfo.easystation.features.gestionClient.mapper.GestionClientMapper;
import org.arinfo.easystation.features.gestionClient.respository.OperationCompteRepo;
import org.arinfo.easystation.features.gestionClient.services.GestionClient;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperationServiceDTO;
import org.arinfo.easystation.features.gestionServiceAuto.dto.VenteHuilePompisteDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.arinfo.easystation.features.gestionServiceAuto.exceptions.GestionServicesAutoException;
import org.arinfo.easystation.features.gestionServiceAuto.respository.VenteHuilePompisteRepo;
import org.arinfo.easystation.features.gestionServiceAuto.services.GestionAutoService;
import org.arinfo.easystation.features.hr.dto.OperationCompteEmployeDTO;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.features.hr.services.HRService;
import org.arinfo.easystation.features.inventaire.entities.Depot;
import org.arinfo.easystation.features.inventaire.entities.Stock;
import org.arinfo.easystation.features.inventaire.exceptions.InventaireException;
import org.arinfo.easystation.features.inventaire.respository.DepotRepo;
import org.arinfo.easystation.features.inventaire.respository.StockRepo;
import org.arinfo.easystation.features.ventes.dto.request.FicheVenteReq;
import org.arinfo.easystation.features.ventes.dto.request.ReglementCaisseReq;
import org.arinfo.easystation.features.ventes.dto.request.VenteHuileRequest;
import org.arinfo.easystation.features.ventes.dto.response.*;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.arinfo.easystation.features.ventes.exceptions.VenteException;
import org.arinfo.easystation.features.ventes.service.BilanEnMatiereService;
import org.arinfo.easystation.features.ventes.service.VenteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class VenteServiceImpl implements VenteService {
    OperationCompteRepo operationCompteRepo;

    SortiePompeRepo sortiePompeRepo;
    GestionAutoService serviceOperationService;
    GestionCarburantService serviceCarburant;
    GestionClient serviceCompteClient;
    BilanEnMatiereService bilanEnMatiereService;
    HRService employeeService;
    FicheVenteJourRepo venteJourRepo;
    PompeRepo pompeRepo;
    VenteCarburantDirectRepo venteCarburantDirectRepo;
    DepotRepo depotRepo;
    ProduitRepo produitRepo;
    StockRepo stockRepo;
    VenteHuilePompisteRepo venteHuilePompisteRepo;
    EmployeeRepo employeeRepo;

    CaisseRepo caisseRepo;


    @Transactional
    @Override
    public FicheVenteJourDTO saveFiche(FicheVenteReq req) throws VenteException {
        try {
            FicheVenteJourDTO ficheVenteJourDTO = new FicheVenteJourDTO();
            ficheVenteJourDTO.setDate(new Date());
            ficheVenteJourDTO.setFicheId(UUID.randomUUID().toString());
            ficheVenteJourDTO.setSortiePompes(new ArrayList<>());
            ficheVenteJourDTO.setBilanEnMatieres(new ArrayList<>());
            ficheVenteJourDTO.setOperationComptes(new ArrayList<>());
            ficheVenteJourDTO.setOperationCompteEmployes(new ArrayList<>());
            ficheVenteJourDTO.setCaisses(new ArrayList<>());
            ficheVenteJourDTO.setVenteHuilePompistes(new ArrayList<>());

            //ficheVente--VenteDirect
            List<VenteCarburantDirectDTO> venteCarburantDirect = venteCarburantDirectRepo.findAllByIndexer(false).stream().map(data -> {
                data.setIndexer(true);
                venteCarburantDirectRepo.save(data);
                return CoreMapper.INSTANCE.fromVenteDirect(data);
            }).collect(Collectors.toList());
            ficheVenteJourDTO.setVenteCarburantDirects(venteCarburantDirect);
            //ficheVente--VenteDirect

            //ficheVente--operationService
            List<OperationServiceDTO> collect = serviceOperationService.getAllBuIndexer().stream().map(data -> {
                try {
                    serviceOperationService.setIndexer(data.getOperationServiceId());
                    return data;
                } catch (GestionServicesAutoException e) {
                    throw new RuntimeException(e);
                }
            }).collect(Collectors.toList());
            ficheVenteJourDTO.setOperationServices(collect);
            //ficheVente--operationService


            //ficheVente--sortiePompe
            req.getSortiePompeRequests().forEach(data -> {
                try {
                    SortiePompeDTO sortiePompeDTO = serviceCarburant.saveSortiePompeDto(data.getPompeId(), data.getPompisteId(), data.getIndice(), data.getIndiceMeca());
                    serviceCarburant.setIndexer(sortiePompeDTO.getIds());
                    ficheVenteJourDTO.getSortiePompes().add(sortiePompeDTO);
                } catch (GestionCarburantException e) {
                    throw new RuntimeException(e);
                }
            });
            //ficheVente--sortiePompe


            //ficheVente--bilan_en_matiere
            req.getBilanEnMatiereRequestList().forEach(data -> {
                try {
                    BilanEnMatiereDTO bilanEnMatiereDTO = bilanEnMatiereService.saveBilan(data.getReservoirId(), data.getQuantiteReel(), data.getQuantiteTheorique());
                    bilanEnMatiereService.setIndexer(bilanEnMatiereDTO.getId());
                    ficheVenteJourDTO.getBilanEnMatieres().add(bilanEnMatiereDTO);
                } catch (GestionCarburantException e) {
                    throw new RuntimeException(e);
                }
            });
            //ficheVente--bilan_en_matiere


            //operation compte client
            //operation client carburant
            req.getCreditDebitRequests().forEach(data -> {
                if (data.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
                    OperationCompteDTO operationCompte = null;
                    try {
                        operationCompte = serviceCompteClient.debit(data.getCompteId(),
                                data.getEmployeId()
                                , data.getMontant()
                                , data.getDescription()
                                , data.getFromWhat(),
                                data.getTypePaiement());
                        serviceCompteClient.setIndexer(operationCompte.getOperationId());
                        ficheVenteJourDTO.getOperationComptes().add(operationCompte);
                    } catch (GestionServicesAutoException e) {
                        throw new RuntimeException(e);
                    } catch (GestionClientException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    OperationCompteDTO operationCompteCredit = null;
                    try {
                        operationCompteCredit = serviceCompteClient.credit(
                                data.getCompteId(),
                                data.getEmployeId(),
                                data.getMontant(),
                                "versement de " + data.getMontant() + " pour regelement d'operation carburant",
                                data.getFromWhat(), data.getTypePaiement());
                        serviceCompteClient.setIndexer(operationCompteCredit.getOperationId());

                        OperationCompteDTO operationCompteDebit = null;
                        operationCompteDebit = serviceCompteClient.debit(
                                data.getCompteId(),
                                data.getEmployeId(),
                                data.getMontant(),
                                data.getDescription(),
                                data.getFromWhat(),
                                data.getTypePaiement());
                        serviceCompteClient.setIndexer(operationCompteDebit.getOperationId());

                        ficheVenteJourDTO.getOperationComptes().add(operationCompteCredit);
                        ficheVenteJourDTO.getOperationComptes().add(operationCompteDebit);
                    } catch (GestionServicesAutoException e) {
                        throw new RuntimeException(e);
                    } catch (GestionClientException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            //operation client carburant

            serviceCompteClient.getAllByIndexer().forEach(data -> {
                ficheVenteJourDTO.getOperationComptes().add(GestionClientMapper.INSTANCE.fromOperationCompte(data));
                try {
                    serviceCompteClient.setIndexer(data.getOperationId());
                } catch (GestionServicesAutoException e) {
                    throw new RuntimeException(e);
                } catch (GestionClientException e) {
                    throw new RuntimeException(e);
                }
            });


            //avance employee
            req.getDebitCreditEmployeReqs().forEach(data -> {
                try {
                    OperationCompteEmployeDTO debit = employeeService.debit(data.getMontant(), data.getDescription(), data.getCompteId());
                    employeeService.setIndexer(debit.getOperationId());
                    ficheVenteJourDTO.getOperationCompteEmployes().add(debit);
                } catch (HRException e) {
                    throw new RuntimeException(e);
                }
            });
            //avance employee

            //vente huile pompiste
            req.getVenteHuileRequests().forEach(data -> {
                VenteHuilePompisteDTO venteHuilePompisteDTO = null;
                try {
                    venteHuilePompisteDTO = saveVenteHuilePompiste(data);
                } catch (InventaireException e) {
                    throw new RuntimeException(e);
                } catch (GestionServicesAutoException e) {
                    throw new RuntimeException(e);
                } catch (GestionClientException e) {
                    throw new RuntimeException(e);
                }
                setIndexerOfVHP(venteHuilePompisteDTO.getId());
                ficheVenteJourDTO.getVenteHuilePompistes().add(venteHuilePompisteDTO);
            });
            //vente huile pompiste

            //caisse
            req.getCaisseReqs().forEach(data -> {
                CaisseDTO caisseDTO = new CaisseDTO();
                caisseDTO.setDate(new Date());
                try {
                    PompisteDTO pompiste = serviceCarburant.getPompiste(data.getPompisteId());
                    caisseDTO.setEmployee(pompiste);
                    caisseDTO.setRendu(data.getMontantRendu());
                    Caisse save = caisseRepo.save(CoreMapper.INSTANCE.fromCaisseDTO(caisseDTO));
                    ficheVenteJourDTO.getCaisses().add(CoreMapper.INSTANCE.fromCaisse(save));
                } catch (GestionCarburantException e) {
                    throw new RuntimeException(e);
                }
            });
            //caisse

//recuperation from request
            FicheVenteJour save = venteJourRepo.save(CoreMapper.INSTANCE.fromFicheDto(ficheVenteJourDTO));
            return CoreMapper.INSTANCE.fromFiche(save);
        } catch (Exception e) {
            throw new VenteException(e.getMessage());
        }
    }

    @Transactional
    @Override
    public FicheVenteJourDTO calculeFiche(FicheVenteJourDTO fiche) {
        HashMap<Long, Double> sommeOperationServiceEspece = new HashMap<>();
        HashMap<Long, Double> sommeOperationServiceGuichet = new HashMap<>();
        HashMap<Long, Double> sommeOperationServiceFidelete = new HashMap<>();
        HashMap<Long, Double> sommeOperationServiceVignete = new HashMap<>();
        HashMap<Long, Double> sommeOperationServiceCheque = new HashMap<>();
        HashMap<Long, Double> sommeOperationServiceClientCompte = new HashMap<>();

        HashMap<Long, Double> sommeCarburantEspece = new HashMap<>();
        HashMap<Long, Double> sommeCarburantGuichet = new HashMap<>();
        HashMap<Long, Double> sommeCarburantFidelete = new HashMap<>();
        HashMap<Long, Double> sommeCarburantVignete = new HashMap<>();
        HashMap<Long, Double> sommeCarburantCheque = new HashMap<>();
        HashMap<Long, Double> sommeCarburantClientCompte = new HashMap<>();

        HashMap<Long, Double> sommeVenteHuileEspece = new HashMap<>();
        HashMap<Long, Double> sommeVenteHuileGuichet = new HashMap<>();
        HashMap<Long, Double> sommeVenteHuileFidelete = new HashMap<>();
        HashMap<Long, Double> sommeVenteHuileVignete = new HashMap<>();
        HashMap<Long, Double> sommeVenteHuileCheque = new HashMap<>();
        HashMap<Long, Double> sommeVenteHuileClientCompte = new HashMap<>();

        fiche.getSortiePompes().forEach(data -> {
            data.getPompistes().getId();
            data.getTotalVendueEnDh();
            if (sommeCarburantEspece.containsKey(data.getPompistes().getId())) {
                sommeCarburantEspece.get(data.getPompistes().getId());
                data.getTotalVendueEnDh();
                sommeCarburantEspece.put(data.getPompistes().getId(), sommeCarburantEspece.get(data.getPompistes().getId()) + data.getTotalVendueEnDh());
            } else
                sommeCarburantEspece.put(data.getPompistes().getId(), data.getTotalVendueEnDh());
        });
        //recuperation des operation compte pour les operation service
        fiche.getOperationComptes().forEach(data -> {
            if (data.getTypeOperation().equals((typeOperationDC.DEBIT))) {
                switch (data.getTypePaiement()) {
                    case VIGNETTE:
                        if (data.getFromWhat().equals(OriginOperation.From_Carburant)) {
                            if (sommeCarburantEspece.containsKey(data.getEmployee().getId()))
                                sommeCarburantEspece.put(data.getEmployee().getId(), sommeCarburantEspece.get(data.getEmployee().getId()) - data.getMontant());
                            if (sommeCarburantVignete.containsKey(data.getEmployee().getId()))
                                sommeCarburantVignete.put(data.getEmployee().getId(), sommeCarburantVignete.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeCarburantVignete.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Operation_Service)) {
                            if (sommeOperationServiceVignete.containsKey(data.getEmployee().getId()))
                                sommeOperationServiceVignete.put(data.getEmployee().getId(), sommeOperationServiceVignete.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeOperationServiceVignete.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Huile_Direct)) {
                            if (sommeVenteHuileVignete.containsKey(data.getEmployee().getId()))
                                sommeVenteHuileVignete.put(data.getEmployee().getId(), sommeVenteHuileVignete.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeVenteHuileVignete.put(data.getEmployee().getId(), data.getMontant());
                        }
                        break;
                    case CHEQUE:
                        if (data.getFromWhat().equals(OriginOperation.From_Carburant)) {
                            if (sommeCarburantEspece.containsKey(data.getEmployee().getId()))
                                sommeCarburantEspece.put(data.getEmployee().getId(), sommeCarburantEspece.get(data.getEmployee().getId()) - data.getMontant());
                            if (sommeCarburantCheque.containsKey(data.getEmployee().getId()))
                                sommeCarburantCheque.put(data.getEmployee().getId(), sommeCarburantCheque.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeCarburantCheque.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Operation_Service)) {
                            if (sommeOperationServiceCheque.containsKey(data.getEmployee().getId()))
                                sommeOperationServiceCheque.put(data.getEmployee().getId(), sommeOperationServiceCheque.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeOperationServiceCheque.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Huile_Direct)) {
                            if (sommeVenteHuileCheque.containsKey(data.getEmployee().getId()))
                                sommeVenteHuileCheque.put(data.getEmployee().getId(), sommeVenteHuileCheque.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeVenteHuileCheque.put(data.getEmployee().getId(), data.getMontant());
                        }
                        break;
                    case CARTE_FIDELITE:
                        if (data.getFromWhat().equals(OriginOperation.From_Carburant)) {
                            if (sommeCarburantEspece.containsKey(data.getEmployee().getId()))
                                sommeCarburantEspece.put(data.getEmployee().getId(), sommeCarburantEspece.get(data.getEmployee().getId()) - data.getMontant());
                            if (sommeCarburantFidelete.containsKey(data.getEmployee().getId()))
                                sommeCarburantFidelete.put(data.getEmployee().getId(), sommeCarburantFidelete.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeCarburantFidelete.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Operation_Service)) {
                            if (sommeCarburantEspece.containsKey(data.getEmployee().getId()))
                                sommeCarburantEspece.put(data.getEmployee().getId(), sommeCarburantEspece.get(data.getEmployee().getId()) - data.getMontant());
                            if (sommeOperationServiceFidelete.containsKey(data.getEmployee().getId()))
                                sommeOperationServiceFidelete.put(data.getEmployee().getId(), sommeOperationServiceFidelete.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeOperationServiceFidelete.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Huile_Direct)) {
                            if (sommeVenteHuileFidelete.containsKey(data.getEmployee().getId()))
                                sommeVenteHuileFidelete.put(data.getEmployee().getId(), sommeVenteHuileFidelete.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeVenteHuileFidelete.put(data.getEmployee().getId(), data.getMontant());
                        }
                        break;
                    case CARTE_GICHET:
                        if (data.getFromWhat().equals(OriginOperation.From_Carburant)) {
                            if (sommeCarburantEspece.containsKey(data.getEmployee().getId()))
                                sommeCarburantEspece.put(data.getEmployee().getId(), sommeCarburantEspece.get(data.getEmployee().getId()) - data.getMontant());
                            if (sommeCarburantGuichet.containsKey(data.getEmployee().getId()))
                                sommeCarburantGuichet.put(data.getEmployee().getId(), sommeCarburantGuichet.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeCarburantGuichet.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Operation_Service)) {
                            if (sommeOperationServiceGuichet.containsKey(data.getEmployee().getId()))
                                sommeOperationServiceGuichet.put(data.getEmployee().getId(), sommeOperationServiceGuichet.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeOperationServiceGuichet.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Huile_Direct)) {
                            if (sommeVenteHuileGuichet.containsKey(data.getEmployee().getId()))
                                sommeVenteHuileGuichet.put(data.getEmployee().getId(), sommeVenteHuileGuichet.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeVenteHuileGuichet.put(data.getEmployee().getId(), data.getMontant());
                        }
                        break;
                    case CLIENT_EN_COMPTE:
                        if (data.getFromWhat().equals(OriginOperation.From_Carburant)) {
                            if (sommeCarburantEspece.containsKey(data.getEmployee().getId()))
                                sommeCarburantEspece.put(data.getEmployee().getId(), sommeCarburantEspece.get(data.getEmployee().getId()) - data.getMontant());
                            if (sommeCarburantClientCompte.containsKey(data.getEmployee().getId()))
                                sommeCarburantClientCompte.put(data.getEmployee().getId(), sommeCarburantClientCompte.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeCarburantClientCompte.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Operation_Service)) {
                            if (sommeOperationServiceClientCompte.containsKey(data.getEmployee().getId()))
                                sommeOperationServiceClientCompte.put(data.getEmployee().getId(), sommeOperationServiceClientCompte.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeOperationServiceClientCompte.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Huile_Direct)) {
                            if (sommeVenteHuileClientCompte.containsKey(data.getEmployee().getId()))
                                sommeVenteHuileClientCompte.put(data.getEmployee().getId(), sommeVenteHuileClientCompte.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeVenteHuileClientCompte.put(data.getEmployee().getId(), data.getMontant());
                        }
                        break;
                    case ESPECES:
                        if (data.getFromWhat().equals(OriginOperation.From_Operation_Service)) {
                            if (sommeOperationServiceEspece.containsKey(data.getEmployee().getId()))
                                sommeOperationServiceEspece.put(data.getEmployee().getId(), sommeOperationServiceEspece.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeOperationServiceEspece.put(data.getEmployee().getId(), data.getMontant());
                        }
                        if (data.getFromWhat().equals(OriginOperation.From_Huile_Direct)) {
                            if (sommeVenteHuileEspece.containsKey(data.getEmployee().getId()))
                                sommeVenteHuileEspece.put(data.getEmployee().getId(), sommeVenteHuileEspece.get(data.getEmployee().getId()) + data.getMontant());
                            else
                                sommeVenteHuileEspece.put(data.getEmployee().getId(), data.getMontant());
                        }
                        break;
                    default:
                        break;
                }
            }
        });
        fiche.setTotalCarburantVenduEspeces(calculateSommeVenteFromMap(sommeCarburantEspece));
        fiche.setTotalCarburantVenduCarte_Guichet(calculateSommeVenteFromMap(sommeCarburantGuichet));
        fiche.setTotalCarburantVenduCarte_Fidelite(calculateSommeVenteFromMap(sommeCarburantFidelete));
        fiche.setTotalCarburantVenduVingnette(calculateSommeVenteFromMap(sommeCarburantVignete));
        fiche.setTotalCarburantVenduCheque(calculateSommeVenteFromMap(sommeCarburantCheque));
        fiche.setTotalCarburantVenduClientEnCompte(calculateSommeVenteFromMap(sommeCarburantClientCompte));

        fiche.setTotalOperationServiceVenduEspeces(calculateSommeVenteFromMap(sommeOperationServiceEspece));
        fiche.setTotalOperationServiceVenduCarte_Guichet(calculateSommeVenteFromMap(sommeOperationServiceGuichet));
        fiche.setTotalOperationServiceVenduCarte_Fidelite(calculateSommeVenteFromMap(sommeOperationServiceFidelete));
        fiche.setTotalOperationServiceVenduVingnette(calculateSommeVenteFromMap(sommeOperationServiceVignete));
        fiche.setTotalOperationServiceVenduCheque(calculateSommeVenteFromMap(sommeOperationServiceCheque));
        fiche.setTotalOperationServiceVenduClientEnCompte(calculateSommeVenteFromMap(sommeOperationServiceClientCompte));

        fiche.setTotalHuileVenduEspeces(calculateSommeVenteFromMap(sommeVenteHuileEspece));
        fiche.setTotalHuileVenduCarte_Guichet(calculateSommeVenteFromMap(sommeVenteHuileGuichet));
        fiche.setTotalHuileVenduCarte_Fidelite(calculateSommeVenteFromMap(sommeVenteHuileFidelete));
        fiche.setTotalHuileVenduVingnette(calculateSommeVenteFromMap(sommeVenteHuileVignete));
        fiche.setTotalHuileVenduCheque(calculateSommeVenteFromMap(sommeVenteHuileCheque));
        fiche.setTotalHuileVenduClientEnCompte(calculateSommeVenteFromMap(sommeVenteHuileClientCompte));

        fiche.getCaisses().forEach(data -> {
            double aRendreCarburant = (
                    (sommeCarburantEspece.get(data.getEmployee().getId())) +
                            (sommeCarburantGuichet.get(data.getEmployee().getId()) != null ? sommeCarburantGuichet.get(data.getEmployee().getId()) : 0) +
                            (sommeCarburantFidelete.get(data.getEmployee().getId()) != null ? sommeCarburantFidelete.get(data.getEmployee().getId()) : 0) +
                            (sommeCarburantVignete.get(data.getEmployee().getId()) != null ? sommeCarburantVignete.get(data.getEmployee().getId()) : 0) +
                            (sommeCarburantCheque.get(data.getEmployee().getId()) != null ? sommeCarburantCheque.get(data.getEmployee().getId()) : 0)) -
                    (sommeCarburantClientCompte.get(data.getEmployee().getId()) != null ? sommeCarburantClientCompte.get(data.getEmployee().getId()) : 0);

            double aRendreHuile =
                    (
                            (sommeVenteHuileEspece.get(data.getEmployee().getId()) != null ? sommeVenteHuileEspece.get(data.getEmployee().getId()) : 0) +
                                    (sommeVenteHuileGuichet.get(data.getEmployee().getId()) != null ? sommeVenteHuileGuichet.get(data.getEmployee().getId()) : 0) +
                                    (sommeVenteHuileFidelete.get(data.getEmployee().getId()) != null ? sommeVenteHuileFidelete.get(data.getEmployee().getId()) : 0) +
                                    (sommeVenteHuileVignete.get(data.getEmployee().getId()) != null ? sommeVenteHuileVignete.get(data.getEmployee().getId()) : 0) +
                                    (sommeVenteHuileCheque.get(data.getEmployee().getId()) != null ? sommeVenteHuileCheque.get(data.getEmployee().getId()) : 0)
                    ) - (sommeVenteHuileClientCompte.get(data.getEmployee().getId()) != null ? sommeVenteHuileClientCompte.get(data.getEmployee().getId()) : 0);
            data.setARendre(aRendreHuile + aRendreCarburant);
            data.setReste(data.getRendu() - data.getARendre());
            caisseRepo.save(CoreMapper.INSTANCE.fromCaisseDTO(data));
        });
        FicheVenteJour save = venteJourRepo.save(CoreMapper.INSTANCE.fromFicheDto(fiche));
        return CoreMapper.INSTANCE.fromFiche(save);
    }

    Double calculateSommeVenteFromMap(HashMap<Long, Double> map) {
        AtomicReference<Double> somme = new AtomicReference<>((double) 0);
        map.forEach((key, value) -> {
            somme.updateAndGet(v -> new Double((double) (v + value)));
        });
        return somme.get();
    }


    @Override
    public FicheVenteResponse getFiche(String id) throws VenteException {
        FicheVenteJour ficheVenteJour = venteJourRepo.findById(id).orElse(null);
        if (ficheVenteJour == null)
            throw new VenteException("fiche vente not found");
        return this.fromFicheDTO(ficheVenteJour);
    }


    @Override
    public List<FicheVenteJourDTO> getAll() {
        List<FicheVenteJourDTO> collect = venteJourRepo.findAll().stream().map(f -> {
            return CoreMapper.INSTANCE.fromFiche(f);
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public List<SortiePompeDTO> getAllByIndexer() {
        return null;
    }

    @Override
    public List<OperationCompte> getAllOperationCompteByIndexer() {
        return serviceCompteClient.getAllByIndexer();
    }

    @Override
    public List<OperationServiceDTO> getAllOperationServiceByIndexer() {
        return serviceOperationService.getAllBuIndexer();
    }

    @Override
    public List<OperationCompteDTO> findAllOperationByIndexerAndFromWhat(FromOperation fromOperation, boolean flag) {
        return this.serviceCompteClient.findAllOperationServiceByIndexerAndFromWhat(fromOperation, flag);
    }

    @Override
    public List<PompeDTO> getAllPompeByIndexer() {
        List<PompeDTO> collect = this.pompeRepo.getAllPompeByIndexer(false).stream().map(data -> {
            return GestionCarburantMapper.INSTANCE.fromPompeToPompeDto(data);
        }).collect(Collectors.toList());
        return collect;
    }


    @Override
    public VenteHuilePompisteDTO saveVenteHuilePompiste(VenteHuileRequest request) throws InventaireException, GestionServicesAutoException, GestionClientException {
        CompteDTO account = serviceCompteClient.getAccount(request.getCompteId());
        Employee employee = employeeRepo.findById(request.getEmployeId()).orElse(null);
        Depot depot = depotRepo.findById(request.getDepotId()).orElse(null);
        if (depot == null)
            throw new InventaireException("depot not found");
        Product product = produitRepo.findById(request.getProductId()).orElse(null);
        if (product == null)
            throw new InventaireException("Product not found");
        List<Stock> stockProduit = stockRepo.findAllByDepot_DepotIdAndProduct_IdProduit(depot.getDepotId(), product.getIdProduit());
        int d = 0;
        Long restQte = 0L;
        for (Stock s : stockProduit) {
            if (s.getDepot().getDepotId() == request.getDepotId()) {
                restQte = s.getQuantite();
                log.info("depot trouver");
                log.info("qunatite dans le depot est:" + s.getQuantite());
                log.info("la qunatite demandée est:" + request.getQuantite());
                if (s.getQuantite() >= request.getQuantite()) {
                    s.setQuantite(s.getQuantite() - request.getQuantite());
                    stockRepo.save(s);
                    d = 1;
                }
            }
            if (d == 0)
                throw new InventaireException("stock insifusant il reste que " + restQte + " unité(s)" + " du  produit:" + product.getNom() + " et vous avez demander " + request.getQuantite() + " unité(s)");
        }
        VenteHuilePompiste venteHuilePompiste = new VenteHuilePompiste();
        venteHuilePompiste.setEmployee(employee);
        venteHuilePompiste.setCompte(GestionClientMapper.INSTANCE.fromCompteDTO(account));
        venteHuilePompiste.setDate(new Date());
        venteHuilePompiste.setProduct(product);
        venteHuilePompiste.setQuantite(request.getQuantite());
        venteHuilePompiste.setIndexer(false);
        venteHuilePompiste.setTypePaiement(request.getTypePaiement());
        VenteHuilePompiste save = venteHuilePompisteRepo.save(venteHuilePompiste);
        if (request.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
            OperationCompteDTO operationCompte = serviceCompteClient.debit(
                    request.getCompteId(),
                    request.getEmployeId()
                    , save.getProduct().getPrix() * save.getQuantite()
                    , "reglement achat huiles/pieces de " + save.getProduct().getPrix() * save.getQuantite()
                    , FromOperation.From_Huile_Direct,
                    request.getTypePaiement());
        }
        else {
            serviceCompteClient.credit(
                    request.getCompteId(),
                    request.getEmployeId(),
                    save.getProduct().getPrix() * save.getQuantite(),
                    "versement de " + save.getProduct().getPrix() * save.getQuantite() + " pour regelement d'operation achat huile/pieces",
                    FromOperation.From_Huile_Direct,
                    request.getTypePaiement());

            serviceCompteClient.debit(
                    request.getCompteId(),
                    request.getEmployeId()
                    , save.getProduct().getPrix() * save.getQuantite()
                    , "reglement achat huiles/pieces de " + save.getProduct().getPrix() * save.getQuantite()
                    , FromOperation.From_Huile_Direct,
                    request.getTypePaiement());
        }
        /*
        *  if (request.getTypePaiement().equals(TypePaiement.CHEQUE)) {
                OperationCompteDTO operationCompteCredit = serviceCompteClient.credit(
                        request.getCompteId(),
                        request.getEmployeId(),
                        save.getProduct().getPrix() * save.getQuantite(),
                        "versement de " + save.getProduct().getPrix() * save.getQuantite() + " pour regelement d'operation achat huile/pieces",
                        FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

                OperationCompteDTO operationCompte = serviceCompteClient.debit(
                        request.getCompteId(),
                        request.getEmployeId()
                        , save.getProduct().getPrix() * save.getQuantite()
                        , "reglement achat huiles/pieces de " + save.getProduct().getPrix() * save.getQuantite()
                        , FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

            }
            if (request.getTypePaiement().equals(TypePaiement.CARTE_GICHET)) {
                OperationCompteDTO operationCompteCredit = serviceCompteClient.credit(
                        request.getCompteId(),
                        request.getEmployeId(),
                        save.getProduct().getPrix() * save.getQuantite(),
                        "versement de " + save.getProduct().getPrix() * save.getQuantite() + " pour regelement d'operation achat huile/pieces",
                        FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

                OperationCompteDTO operationCompte = serviceCompteClient.debit(
                        request.getCompteId(),
                        request.getEmployeId()
                        , save.getProduct().getPrix() * save.getQuantite()
                        , "reglement achat huiles/pieces de " + save.getProduct().getPrix() * save.getQuantite()
                        , FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

            }
            if (request.getTypePaiement().equals(TypePaiement.VIGNETTE)) {
                OperationCompteDTO operationCompteCredit = serviceCompteClient.credit(
                        request.getCompteId(),
                        request.getEmployeId(),
                        save.getProduct().getPrix() * save.getQuantite(),
                        "versement de " + save.getProduct().getPrix() * save.getQuantite() + " pour regelement d'operation achat huile/pieces",
                        FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

                OperationCompteDTO operationCompte = serviceCompteClient.debit(
                        request.getCompteId(),
                        request.getEmployeId()
                        , save.getProduct().getPrix() * save.getQuantite()
                        , "reglement achat huiles/pieces de " + save.getProduct().getPrix() * save.getQuantite()
                        , FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

            }
            if (request.getTypePaiement().equals(TypePaiement.ESPECES)) {
                OperationCompteDTO operationCompteCredit = serviceCompteClient.credit(
                        request.getCompteId(),
                        request.getEmployeId(),
                        save.getProduct().getPrix() * save.getQuantite(),
                        "versement de " + save.getProduct().getPrix() * save.getQuantite() + " pour regelement d'operation achat huile/pieces",
                        FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

                OperationCompteDTO operationCompte = serviceCompteClient.debit(
                        request.getCompteId(),
                        request.getEmployeId()
                        , save.getProduct().getPrix() * save.getQuantite()
                        , "reglement achat huiles/pieces de " + save.getProduct().getPrix() * save.getQuantite()
                        , FromOperation.From_Huile_Direct,
                        request.getTypePaiement());

            }*/
        return CoreMapper.INSTANCE.fromVenteHuilePompiste(save);
    }

    @Override
    public void setIndexerOfVHP(long id) {
        VenteHuilePompiste venteHuilePompiste = venteHuilePompisteRepo.findById(id).orElse(null);
        if (venteHuilePompiste == null)
            throw new RuntimeException("vente huile pompiste not found");
        venteHuilePompiste.setIndexer(true);
        venteHuilePompisteRepo.save(venteHuilePompiste);
    }

    @Override
    public CaisseDTO reglerCaisse(ReglementCaisseReq caisseReq) throws VenteException {
        Caisse caisse = caisseRepo.findById(caisseReq.getCaisseId()).orElse(null);
        if (caisse == null)
            throw new VenteException("caisse introuvable");
        caisse.setRendu(caisseReq.getRendu());
        caisse.setReste(
                caisse.getRendu() - caisse.getARendre()
        );
        Caisse save = caisseRepo.save(caisse);
        return CoreMapper.INSTANCE.fromCaisse(save);
    }

    public FicheVenteResponse fromFicheDTO(FicheVenteJour fiche) {
        FicheVenteResponse response = new FicheVenteResponse();
        response.setDate(fiche.getDate());
        fiche.getSortiePompes().forEach(sp -> {
            response.getSortiePompes().add(
                    SortiePompeForFicheVenteResponse.builder()
                            .currentIndex(sp.getCurentIndex())
                            .lastIndex(sp.getLastIndex())
                            .pompeName(sp.getPompe().getNom())
                            .pompisteName(sp.getPompistes().getNom() + " " + sp.getPompistes().getPrenom())
                            .totalVenduL(sp.getTotalVendueEnLitre())
                            .totalVenduDh(sp.getTotalVendueEnDh())
                            .build());
        });
        fiche.getVenteCarburantDirects().forEach(item -> {
            response.getVenteCarburantDirects().add(VenteDirectCarburantForFicheVenteResponse.builder()
                    .commande(String.valueOf(item.getCommande().getCommandeId()))
                    .customerName(item.getClient().getNomComplet())
                    .date(item.getDate())
                    .montant(item.getMontant())
                    .build());
        });
        fiche.getVenteHuilePompistes().forEach(item -> {
            response.getVenteHuilePompistes().add(VenteHuilePompisteForFicheVenteResponse.builder()
                    .qte(item.getQuantite())
                    .productName(item.getProduct().getNom())
                    .montant(item.getQuantite() * item.getProduct().getPrix())
                    .pompisteName(item.getEmployee().getNom() + " " + item.getEmployee().getPrenom())
                    .build());
        });
        fiche.getOperationServices().forEach(item -> {
            response.getOperationServices().add(OperationServiceForFicheVenteResponse.builder()
                    .customerName(item.getClient().getNomComplet())
                    .operateurName(item.getOperateur().getNom() + " " + item.getOperateur().getPrenom())
                    .montant(item.getTotalApayer())
                    .build());
        });
        fiche.getOperationComptes().forEach(item -> {
            response.getOperationComptes().add(OperationCompteClientForFicheVenteResponse.builder()
                    .description(item.getDescription())
                    .typeOperation(String.valueOf(item.getTypeOperation()))
                    .montant(item.getMontant())
                    .customerName(item.getCompte().getClient().getNomComplet())
                    .build());
        });
        fiche.getOperationCompteEmployes().forEach(item -> {
            response.getOperationCompteEmployes().add(OperationCompteEmployeeForFicheVenteResponse.builder()
                    .numeroOperation(item.getOperationId())
                    .description(item.getDescription())
                    .montant(item.getMontant())
                    .typeOperation(String.valueOf(item.getTypeOperation()))
                    .build());
        });
        fiche.getBilanEnMatieres().forEach(item -> {
            response.getBilanEnMatieres().add(BilanEnMatieresForFicheVenteResponse.builder()
                    .ecart(item.getEcart())
                    .qteReel(item.getQuantiteReel())
                    .qtethr(item.getQuantitetheorique())
                    .reservoirName(item.getReservoir().getNom())
                    .build());
        });
        fiche.getCaisses().forEach(item -> {
            response.getCaisses().add(CaisseForFicheVenteResponse.builder()
                    .aRendu(item.getARendu())
                    .rendu(item.getRendu())
                    .rest(item.getReste())
                    .date(item.getDate())
                    .pompisteName(item.getEmployee().getNom() + " " + item.getEmployee().getPrenom())
                    .build());
        });
        response.setVenteCarburantDetails(VenteCarburantDetails.builder()
                .totalCarburantVendu(fiche.getTotalCarburantVendu())
                .totalCarburantVenduEspeces(fiche.getTotalCarburantVenduEspeces())
                .totalCarburantVenduCarte_Guichet(fiche.getTotalCarburantVenduCarte_Guichet())
                .totalCarburantVenduCarte_Fidelite(fiche.getTotalCarburantVenduCarte_Fidelite())
                .totalCarburantVenduCheque(fiche.getTotalCarburantVenduCheque())
                .totalCarburantVenduVingnette(fiche.getTotalCarburantVenduVingnette())
                .totalCarburantVenduClientEnCompte(fiche.getTotalCarburantVenduClientEnCompte())
                .build());
        response.setVenteHuileDetails(VenteHuileDetails.builder()
                .totalHuileVenduEspeces(fiche.getTotalHuileVenduEspeces())
                .totalHuileVenduCarte_Guichet(fiche.getTotalHuileVenduCarte_Guichet())
                .totalHuileVenduCarte_Fidelite(fiche.getTotalHuileVenduCarte_Fidelite())
                .totalHuileVenduCheque(fiche.getTotalHuileVenduCheque())
                .totalHuileVenduVingnette(fiche.getTotalHuileVenduVingnette())
                .totalHuileVenduClientEnCompte(fiche.getTotalHuileVenduClientEnCompte())
                .build());
        response.setVenteOperationServiceDetails(VenteOperationServiceDetails.builder()
                .totalOperationService(fiche.getTotalOperationService())
                .totalOperationServiceVenduEspeces(fiche.getTotalOperationServiceVenduEspeces())
                .totalOperationServiceVenduCarte_Guichet(fiche.getTotalOperationServiceVenduCarte_Guichet())
                .totalOperationServiceVenduCarte_Fidelite(fiche.getTotalOperationServiceVenduCarte_Fidelite())
                .totalOperationServiceVenduCheque(fiche.getTotalOperationServiceVenduCheque())
                .totalOperationServiceVenduClientEnCompte(fiche.getTotalOperationServiceVenduClientEnCompte())
                .build());
        return response;
    }


    //@Override
    public FicheVenteJourDTO calculeFichee(FicheVenteJourDTO fiche) {
        Map<Long, Double> totalVenteHuilePompiste = new HashMap<>();
        Map<Long, Double> totalVenteHuilePompisteEspece = new HashMap<>();
        Map<Long, Double> totalVenteHuilePompisteCarteGuichet = new HashMap<>();
        Map<Long, Double> totalVenteHuilePompisteCarteFidelite = new HashMap<>();
        Map<Long, Double> totalVenteHuilePompisteCheque = new HashMap<>();
        Map<Long, Double> totalVenteHuilePompisteVignette = new HashMap<>();
        Map<Long, Double> totalVenteHuilePompisteClientEncompte = new HashMap<>();

        Map<Long, Double> totalVenteCarburantPompiste = new HashMap<>();
        Map<Long, Double> totalVenteCarburantPompisteEspece = new HashMap<>();
        Map<Long, Double> totalVenteCarburantPompisteCarteGuichet = new HashMap<>();
        Map<Long, Double> totalVenteCarburantPompisteCarteFidelite = new HashMap<>();
        Map<Long, Double> totalVenteCarburantPompisteCheque = new HashMap<>();
        Map<Long, Double> totalVenteCarburantPompisteVignette = new HashMap<>();
        Map<Long, Double> totalVenteCarburantPompisteClientEncompte = new HashMap<>();
        fiche.setTotalOperationServiceVenduCheque(0);
        fiche.setTotalOperationServiceVenduVingnette(0);
        fiche.setTotalOperationServiceVenduCarte_Guichet(0);
        fiche.setTotalOperationServiceVenduCarte_Fidelite(0);
        fiche.setTotalOperationServiceVenduClientEnCompte(0);
        fiche.setTotalOperationServiceVenduEspeces(0);
        //recuperation des operation compte pour les operation service
        serviceCompteClient.getAllByIndexer().forEach(data -> {
            fiche.getOperationComptes().add(GestionClientMapper.INSTANCE.fromOperationCompte(data));
            try {
                serviceCompteClient.setIndexer(data.getOperationId());
            } catch (GestionServicesAutoException e) {
                throw new RuntimeException(e);
            } catch (GestionClientException e) {
                throw new RuntimeException(e);
            }
        });
        //recuperation des operation compte pour les operation service
        fiche.getOperationComptes().forEach(data -> {
            if (data.getFromWhat().equals(FromOperation.From_Carburant) &&
                    data.getTypeOperation().equals((typeOperationDC.DEBIT))) {
                if (data.getTypePaiement().equals(TypePaiement.CHEQUE)) {
                    if (totalVenteCarburantPompisteCheque.containsKey(data.getEmployee().getId()))
                        totalVenteCarburantPompisteCheque.put(
                                data.getEmployee().getId(),
                                totalVenteCarburantPompisteCheque.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteCarburantPompisteCheque.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalCarburantVenduCheque(fiche.getTotalCarburantVenduCheque() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.VIGNETTE)) {
                    if (totalVenteCarburantPompisteVignette.containsKey(data.getEmployee().getId()))
                        totalVenteCarburantPompisteVignette.put(
                                data.getEmployee().getId(),
                                totalVenteCarburantPompisteVignette.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteCarburantPompisteVignette.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalCarburantVenduVingnette(fiche.getTotalCarburantVenduVingnette() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_GICHET)) {
                    if (totalVenteCarburantPompisteCarteGuichet.containsKey(data.getEmployee().getId()))
                        totalVenteCarburantPompisteCarteGuichet.put(
                                data.getEmployee().getId(),
                                totalVenteCarburantPompisteCarteGuichet.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteCarburantPompisteCarteGuichet.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalCarburantVenduCarte_Guichet(fiche.getTotalCarburantVenduCarte_Guichet() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_FIDELITE)) {
                    if (totalVenteCarburantPompisteCarteFidelite.containsKey(data.getEmployee().getId()))
                        totalVenteCarburantPompisteCarteFidelite.put(
                                data.getEmployee().getId(),
                                totalVenteCarburantPompisteCarteFidelite.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteCarburantPompisteCarteFidelite.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalCarburantVenduCarte_Fidelite(fiche.getTotalCarburantVenduCarte_Fidelite() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
                    if (totalVenteCarburantPompisteClientEncompte.containsKey(data.getEmployee().getId()))
                        totalVenteCarburantPompisteClientEncompte.put(
                                data.getEmployee().getId(),
                                totalVenteCarburantPompisteClientEncompte.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteCarburantPompisteClientEncompte.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalCarburantVenduClientEnCompte(fiche.getTotalCarburantVenduClientEnCompte() + data.getMontant());
                }
            } else if (data.getFromWhat().equals(FromOperation.From_Huile_Direct) &&
                    data.getTypeOperation().equals((typeOperationDC.DEBIT))) {
                System.out.println(data.getFromWhat().toString());
                if (data.getTypePaiement().equals(TypePaiement.CHEQUE)) {
                    if (totalVenteHuilePompisteCheque.containsKey(data.getEmployee().getId()))
                        totalVenteHuilePompisteCheque.put(
                                data.getEmployee().getId(),
                                totalVenteHuilePompisteCheque.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteHuilePompisteCheque.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalHuileVenduCheque(fiche.getTotalHuileVenduCheque() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.VIGNETTE)) {
                    if (totalVenteHuilePompisteVignette.containsKey(data.getEmployee().getId()))
                        totalVenteHuilePompisteVignette.put(
                                data.getEmployee().getId(),
                                totalVenteHuilePompisteVignette.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteHuilePompisteVignette.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalHuileVenduVingnette(fiche.getTotalHuileVenduVingnette() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_GICHET)) {
                    if (totalVenteHuilePompisteCarteGuichet.containsKey(data.getEmployee().getId()))
                        totalVenteHuilePompisteCarteGuichet.put(
                                data.getEmployee().getId(),
                                totalVenteHuilePompisteCarteGuichet.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteHuilePompisteCarteGuichet.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalHuileVenduCarte_Guichet(fiche.getTotalHuileVenduCarte_Guichet() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_FIDELITE)) {
                    if (totalVenteHuilePompisteCarteFidelite.containsKey(data.getEmployee().getId()))
                        totalVenteHuilePompisteCarteFidelite.put(
                                data.getEmployee().getId(),
                                totalVenteHuilePompisteCarteFidelite.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteHuilePompisteCarteFidelite.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalHuileVenduCarte_Fidelite(fiche.getTotalHuileVenduCarte_Fidelite() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
                    if (totalVenteHuilePompisteClientEncompte.containsKey(data.getEmployee().getId()))
                        totalVenteHuilePompisteClientEncompte.put(
                                data.getEmployee().getId(),
                                totalVenteHuilePompisteClientEncompte.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteHuilePompisteClientEncompte.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalHuileVenduClientEnCompte(fiche.getTotalHuileVenduClientEnCompte() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.ESPECES)) {
                    if (totalVenteHuilePompisteEspece.containsKey(data.getEmployee().getId()))
                        totalVenteHuilePompisteEspece.put(
                                data.getEmployee().getId(),
                                totalVenteHuilePompisteEspece.get(data.getEmployee().getId()) + data.getMontant()
                        );
                    else
                        totalVenteHuilePompisteEspece.put(data.getEmployee().getId(), data.getMontant());
                    fiche.setTotalHuileVenduEspeces(fiche.getTotalHuileVenduEspeces() + data.getMontant());
                }

                if (totalVenteHuilePompiste.containsKey(data.getEmployee().getId())) {
                    totalVenteHuilePompiste.put(
                            data.getEmployee().getId(),
                            totalVenteHuilePompiste.get(data.getEmployee().getId()) +
                                    data.getMontant()
                    );
                } else
                    totalVenteHuilePompiste.put(data.getEmployee().getId(), data.getMontant());
            } else if (data.getFromWhat().equals(FromOperation.From_Operation_Service) &&
                    data.getTypeOperation().equals((typeOperationDC.DEBIT))) {
                System.out.println(data.getFromWhat());
                if (data.getTypePaiement().equals(TypePaiement.CHEQUE)) {
                    fiche.setTotalOperationServiceVenduCheque(
                            fiche.getTotalOperationServiceVenduCheque() + data.getMontant()
                    );
                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.VIGNETTE)) {
                    fiche.setTotalOperationServiceVenduVingnette(
                            fiche.getTotalOperationServiceVenduVingnette() + data.getMontant()
                    );
                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_GICHET)) {
                    fiche.setTotalOperationServiceVenduCarte_Guichet(
                            fiche.getTotalOperationServiceVenduCarte_Guichet() + data.getMontant()
                    );
                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_FIDELITE)) {
                    fiche.setTotalOperationServiceVenduCarte_Fidelite(
                            fiche.getTotalOperationServiceVenduCarte_Fidelite() + data.getMontant()
                    );
                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
                    fiche.setTotalOperationServiceVenduClientEnCompte(
                            fiche.getTotalOperationServiceVenduClientEnCompte() + data.getMontant()
                    );
                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
                } else if (data.getTypePaiement().equals(TypePaiement.ESPECES)) {
                    fiche.setTotalOperationServiceVenduEspeces(
                            fiche.getTotalOperationServiceVenduEspeces() + data.getMontant()
                    );
                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
                }
            }

        });

        fiche.getSortiePompes().forEach(sp -> {
            System.out.println("id:" + sp.getPompistes().getId());
            System.out.println("montant:" + sp.getTotalVendueEnDh());
            if (totalVenteCarburantPompiste.containsKey(sp.getPompistes().getId())) {
                totalVenteCarburantPompiste.put
                        (
                                sp.getPompistes().getId(),
                                totalVenteCarburantPompiste.get(sp.getPompistes().getId()) +
                                        sp.getTotalVendueEnDh()
                        );
            } else {
                totalVenteCarburantPompiste.put(sp.getPompistes().getId(), sp.getTotalVendueEnDh());
            }
            fiche.setTotalCarburantVendu(
                    fiche.getTotalCarburantVendu() + sp.getTotalVendueEnDh()
            );
        });
        //affectation des 0 aux vente chaque pompiste pour le calcule
        employeeService.getAllEmploye().forEach(emp -> {
            if (emp instanceof PompisteDTO) {

                if (!totalVenteHuilePompiste.containsKey(emp.getId()))
                    totalVenteHuilePompiste.put(emp.getId(), 0.0);

                if (!totalVenteHuilePompisteEspece.containsKey(emp.getId())) {
                    totalVenteHuilePompisteEspece.put(emp.getId(), 0.0);
                }

                if (!totalVenteHuilePompisteCarteGuichet.containsKey(emp.getId())) {
                    totalVenteHuilePompisteCarteGuichet.put(emp.getId(), 0.0);
                }

                if (!totalVenteHuilePompisteCarteFidelite.containsKey(emp.getId())) {
                    totalVenteHuilePompisteCarteFidelite.put(emp.getId(), 0.0);
                }

                if (!totalVenteHuilePompisteCheque.containsKey(emp.getId())) {
                    totalVenteHuilePompisteCheque.put(emp.getId(), 0.0);
                }

                if (!totalVenteHuilePompisteVignette.containsKey(emp.getId())) {
                    totalVenteHuilePompisteVignette.put(emp.getId(), 0.0);
                }

                if (!totalVenteHuilePompisteClientEncompte.containsKey(emp.getId())) {
                    totalVenteHuilePompisteClientEncompte.put(emp.getId(), 0.0);
                }

                //carburant
                if (!totalVenteCarburantPompiste.containsKey(emp.getId())) {
                    totalVenteCarburantPompiste.put(emp.getId(), 0.0);
                }

                if (!totalVenteCarburantPompisteEspece.containsKey(emp.getId())) {
                    totalVenteCarburantPompisteEspece.put(emp.getId(), 0.0);
                }

                if (!totalVenteCarburantPompisteCarteGuichet.containsKey(emp.getId())) {
                    totalVenteCarburantPompisteCarteGuichet.put(emp.getId(), 0.0);
                }

                if (!totalVenteCarburantPompisteCarteFidelite.containsKey(emp.getId())) {
                    totalVenteCarburantPompisteCarteFidelite.put(emp.getId(), 0.0);
                }

                if (!totalVenteCarburantPompisteCheque.containsKey(emp.getId())) {
                    totalVenteCarburantPompisteCheque.put(emp.getId(), 0.0);
                }

                if (!totalVenteCarburantPompisteVignette.containsKey(emp.getId())) {
                    totalVenteCarburantPompisteVignette.put(emp.getId(), 0.0);
                }

                if (!totalVenteCarburantPompisteClientEncompte.containsKey(emp.getId())) {
                    totalVenteCarburantPompisteClientEncompte.put(emp.getId(), 0.0);
                }
            }
        });


        // forcer 0 pour les valeur de vente par type comme valeur par default dans ficheVenteJour
        fiche.setTotalHuileVenduEspeces(0);
        fiche.setTotalHuileVenduCarte_Fidelite(0);
        fiche.setTotalHuileVenduCarte_Guichet(0);
        fiche.setTotalHuileVenduCheque(0);
        fiche.setTotalHuileVenduVingnette(0);
        fiche.setTotalHuileVenduClientEnCompte(0);
        fiche.getCaisses().forEach(c -> {
            double aRendreCarburant = 0;
            double aRendreHuile = 0;
            //Huile
            aRendreHuile = totalVenteHuilePompiste.get(c.getEmployee().getId()) -
                    totalVenteHuilePompisteClientEncompte.get(c.getEmployee().getId());

            fiche.setTotalHuileVenduEspeces(
                    fiche.getTotalHuileVenduEspeces() + totalVenteHuilePompisteEspece.get(c.getEmployee().getId())
            );

            fiche.setTotalHuileVenduCarte_Fidelite(
                    fiche.getTotalHuileVenduCarte_Fidelite() + totalVenteHuilePompisteCarteFidelite.get(c.getEmployee().getId())
            );

            fiche.setTotalHuileVenduCarte_Guichet(
                    fiche.getTotalHuileVenduCarte_Guichet() + totalVenteHuilePompisteCarteGuichet.get(c.getEmployee().getId())
            );

            fiche.setTotalHuileVenduCheque(
                    fiche.getTotalHuileVenduCheque() + totalVenteHuilePompisteCheque.get(c.getEmployee().getId())
            );

            fiche.setTotalHuileVenduVingnette(
                    fiche.getTotalHuileVenduVingnette() + totalVenteHuilePompisteVignette.get(c.getEmployee().getId())
            );

            fiche.setTotalHuileVenduClientEnCompte(
                    fiche.getTotalHuileVenduClientEnCompte() + totalVenteHuilePompisteClientEncompte.get(c.getEmployee().getId())
            );
            fiche.setTotalHuile(
                    fiche.getTotalHuile() + totalVenteHuilePompiste.get(c.getEmployee().getId())
            );
            //Huile
            //carburant
            aRendreCarburant = totalVenteCarburantPompiste.get(c.getEmployee().getId()) -
                    totalVenteCarburantPompisteClientEncompte.get(c.getEmployee().getId());
            //carburant
            c.setARendre(aRendreHuile + aRendreCarburant);
            c.setReste(c.getRendu() - c.getARendre());
            caisseRepo.save(CoreMapper.INSTANCE.fromCaisseDTO(c));
        });

        fiche.setTotalCarburantVenduEspeces(
                fiche.getTotalCarburantVendu() -
                        (fiche.getTotalCarburantVenduCarte_Guichet()
                                + fiche.getTotalCarburantVenduCarte_Fidelite()
                                + fiche.getTotalCarburantVenduCheque()
                                + fiche.getTotalCarburantVenduVingnette()
                                + fiche.getTotalCarburantVenduClientEnCompte()
                        )
        );
        FicheVenteJour save = venteJourRepo.save(CoreMapper.INSTANCE.fromFicheDto(fiche));
        return CoreMapper.INSTANCE.fromFiche(save);
    }


//             else if (data.getFromWhat().equals(FromOperation.From_Huile_Direct) &&
//                    data.getTypeOperation().equals((typeOperationDC.DEBIT))) {
//                System.out.println(data.getFromWhat().toString());
//                if (data.getTypePaiement().equals(TypePaiement.CHEQUE)) {
//                    if (totalVenteHuilePompisteCheque.containsKey(data.getEmployee().getId()))
//                        totalVenteHuilePompisteCheque.put(
//                                data.getEmployee().getId(),
//                                totalVenteHuilePompisteCheque.get(data.getEmployee().getId()) + data.getMontant()
//                        );
//                    else
//                        totalVenteHuilePompisteCheque.put(data.getEmployee().getId(), data.getMontant());
//                    fiche.setTotalHuileVenduCheque(fiche.getTotalHuileVenduCheque() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.VIGNETTE)) {
//                    if (totalVenteHuilePompisteVignette.containsKey(data.getEmployee().getId()))
//                        totalVenteHuilePompisteVignette.put(
//                                data.getEmployee().getId(),
//                                totalVenteHuilePompisteVignette.get(data.getEmployee().getId()) + data.getMontant()
//                        );
//                    else
//                        totalVenteHuilePompisteVignette.put(data.getEmployee().getId(), data.getMontant());
//                    fiche.setTotalHuileVenduVingnette(fiche.getTotalHuileVenduVingnette() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_GICHET)) {
//                    if (totalVenteHuilePompisteCarteGuichet.containsKey(data.getEmployee().getId()))
//                        totalVenteHuilePompisteCarteGuichet.put(
//                                data.getEmployee().getId(),
//                                totalVenteHuilePompisteCarteGuichet.get(data.getEmployee().getId()) + data.getMontant()
//                        );
//                    else
//                        totalVenteHuilePompisteCarteGuichet.put(data.getEmployee().getId(), data.getMontant());
//                    fiche.setTotalHuileVenduCarte_Guichet(fiche.getTotalHuileVenduCarte_Guichet() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_FIDELITE)) {
//                    if (totalVenteHuilePompisteCarteFidelite.containsKey(data.getEmployee().getId()))
//                        totalVenteHuilePompisteCarteFidelite.put(
//                                data.getEmployee().getId(),
//                                totalVenteHuilePompisteCarteFidelite.get(data.getEmployee().getId()) + data.getMontant()
//                        );
//                    else
//                        totalVenteHuilePompisteCarteFidelite.put(data.getEmployee().getId(), data.getMontant());
//                    fiche.setTotalHuileVenduCarte_Fidelite(fiche.getTotalHuileVenduCarte_Fidelite() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
//                    if (totalVenteHuilePompisteClientEncompte.containsKey(data.getEmployee().getId()))
//                        totalVenteHuilePompisteClientEncompte.put(
//                                data.getEmployee().getId(),
//                                totalVenteHuilePompisteClientEncompte.get(data.getEmployee().getId()) + data.getMontant()
//                        );
//                    else
//                        totalVenteHuilePompisteClientEncompte.put(data.getEmployee().getId(), data.getMontant());
//                    fiche.setTotalHuileVenduClientEnCompte(fiche.getTotalHuileVenduClientEnCompte() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.ESPECES)) {
//                    if (totalVenteHuilePompisteEspece.containsKey(data.getEmployee().getId()))
//                        totalVenteHuilePompisteEspece.put(
//                                data.getEmployee().getId(),
//                                totalVenteHuilePompisteEspece.get(data.getEmployee().getId()) + data.getMontant()
//                        );
//                    else
//                        totalVenteHuilePompisteEspece.put(data.getEmployee().getId(), data.getMontant());
//                    fiche.setTotalHuileVenduEspeces(fiche.getTotalHuileVenduEspeces() + data.getMontant());
//                }
//
//                if (totalVenteHuilePompiste.containsKey(data.getEmployee().getId())) {
//                    totalVenteHuilePompiste.put(
//                            data.getEmployee().getId(),
//                            totalVenteHuilePompiste.get(data.getEmployee().getId()) +
//                                    data.getMontant()
//                    );
//                } else
//                    totalVenteHuilePompiste.put(data.getEmployee().getId(), data.getMontant());
//            } else if (data.getFromWhat().equals(FromOperation.From_Operation_Service) &&
//                    data.getTypeOperation().equals((typeOperationDC.DEBIT))) {
//                System.out.println(data.getFromWhat());
//                if (data.getTypePaiement().equals(TypePaiement.CHEQUE)) {
//                    fiche.setTotalOperationServiceVenduCheque(
//                            fiche.getTotalOperationServiceVenduCheque() + data.getMontant()
//                    );
//                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.VIGNETTE)) {
//                    fiche.setTotalOperationServiceVenduVingnette(
//                            fiche.getTotalOperationServiceVenduVingnette() + data.getMontant()
//                    );
//                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_GICHET)) {
//                    fiche.setTotalOperationServiceVenduCarte_Guichet(
//                            fiche.getTotalOperationServiceVenduCarte_Guichet() + data.getMontant()
//                    );
//                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.CARTE_FIDELITE)) {
//                    fiche.setTotalOperationServiceVenduCarte_Fidelite(
//                            fiche.getTotalOperationServiceVenduCarte_Fidelite() + data.getMontant()
//                    );
//                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.CLIENT_EN_COMPTE)) {
//                    fiche.setTotalOperationServiceVenduClientEnCompte(
//                            fiche.getTotalOperationServiceVenduClientEnCompte() + data.getMontant()
//                    );
//                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
//                } else if (data.getTypePaiement().equals(TypePaiement.ESPECES)) {
//                    fiche.setTotalOperationServiceVenduEspeces(
//                            fiche.getTotalOperationServiceVenduEspeces() + data.getMontant()
//                    );
//                    fiche.setTotalOperationService(fiche.getTotalOperationService() + data.getMontant());
//                }
//            }
//
//        });
//
//        fiche.getSortiePompes().forEach(sp -> {
//            System.out.println("id:" + sp.getPompistes().getId());
//            System.out.println("montant:" + sp.getTotalVendueEnDh());
//            if (totalVenteCarburantPompiste.containsKey(sp.getPompistes().getId())) {
//                totalVenteCarburantPompiste.put
//                        (
//                                sp.getPompistes().getId(),
//                                totalVenteCarburantPompiste.get(sp.getPompistes().getId()) +
//                                        sp.getTotalVendueEnDh()
//                        );
//            } else {
//                totalVenteCarburantPompiste.put(sp.getPompistes().getId(), sp.getTotalVendueEnDh());
//            }
//            fiche.setTotalCarburantVendu(
//                    fiche.getTotalCarburantVendu() + sp.getTotalVendueEnDh()
//            );
//        });
//        //affectation des 0 aux vente chaque pompiste pour le calcule
//        employeeService.getAllEmploye().forEach(emp -> {
//            if (emp instanceof PompisteDTO) {
//
//                if (!totalVenteHuilePompiste.containsKey(emp.getId()))
//                    totalVenteHuilePompiste.put(emp.getId(), 0.0);
//
//                if (!totalVenteHuilePompisteEspece.containsKey(emp.getId())) {
//                    totalVenteHuilePompisteEspece.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteHuilePompisteCarteGuichet.containsKey(emp.getId())) {
//                    totalVenteHuilePompisteCarteGuichet.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteHuilePompisteCarteFidelite.containsKey(emp.getId())) {
//                    totalVenteHuilePompisteCarteFidelite.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteHuilePompisteCheque.containsKey(emp.getId())) {
//                    totalVenteHuilePompisteCheque.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteHuilePompisteVignette.containsKey(emp.getId())) {
//                    totalVenteHuilePompisteVignette.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteHuilePompisteClientEncompte.containsKey(emp.getId())) {
//                    totalVenteHuilePompisteClientEncompte.put(emp.getId(), 0.0);
//                }
//
//                //carburant
//                if (!totalVenteCarburantPompiste.containsKey(emp.getId())) {
//                    totalVenteCarburantPompiste.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteCarburantPompisteEspece.containsKey(emp.getId())) {
//                    totalVenteCarburantPompisteEspece.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteCarburantPompisteCarteGuichet.containsKey(emp.getId())) {
//                    totalVenteCarburantPompisteCarteGuichet.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteCarburantPompisteCarteFidelite.containsKey(emp.getId())) {
//                    totalVenteCarburantPompisteCarteFidelite.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteCarburantPompisteCheque.containsKey(emp.getId())) {
//                    totalVenteCarburantPompisteCheque.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteCarburantPompisteVignette.containsKey(emp.getId())) {
//                    totalVenteCarburantPompisteVignette.put(emp.getId(), 0.0);
//                }
//
//                if (!totalVenteCarburantPompisteClientEncompte.containsKey(emp.getId())) {
//                    totalVenteCarburantPompisteClientEncompte.put(emp.getId(), 0.0);
//                }
//            }
//        });
//
//
//        // forcer 0 pour les valeur de vente par type comme valeur par default dans ficheVenteJour
//        System.out.println("#############Huile#############");
//        System.out.println("totalVenteHuilePompiste:" + totalVenteHuilePompiste);
//        System.out.println("totalVenteHuilePompisteEspece:" + totalVenteHuilePompisteEspece);
//        System.out.println("totalVenteHuilePompisteCarteGuichet:" + totalVenteHuilePompisteCarteGuichet);
//        System.out.println("totalVenteHuilePompisteCarteFidelite:" + totalVenteHuilePompisteCarteFidelite);
//        System.out.println("totalVenteHuilePompisteCheque:" + totalVenteHuilePompisteCheque);
//        System.out.println("totalVenteHuilePompisteVignette:" + totalVenteHuilePompisteVignette);
//        System.out.println("totalVenteHuilePompisteClientEncompte:" + totalVenteHuilePompisteClientEncompte);
//        System.out.println("#############carburant#############");
//        System.out.println("totalVenteCarburantPompiste:" + totalVenteCarburantPompiste);
//        System.out.println("totalVenteCarburantPompisteEspece:" + totalVenteCarburantPompisteEspece);
//        System.out.println("totalVenteCarburantPompisteCarteGuichet" + totalVenteCarburantPompisteCarteGuichet);
//        System.out.println("totalVenteCarburantPompisteCarteFidelite:" + totalVenteCarburantPompisteCarteFidelite);
//        System.out.println("totalVenteCarburantPompisteCheque" + totalVenteCarburantPompisteCheque);
//        System.out.println("totalVenteCarburantPompisteVignette:" + totalVenteCarburantPompisteVignette);
//        System.out.println("totalVenteCarburantPompisteClientEncompte:" + totalVenteCarburantPompisteClientEncompte);
//        fiche.setTotalHuileVenduEspeces(0);
//        fiche.setTotalHuileVenduCarte_Fidelite(0);
//        fiche.setTotalHuileVenduCarte_Guichet(0);
//        fiche.setTotalHuileVenduCheque(0);
//        fiche.setTotalHuileVenduVingnette(0);
//        fiche.setTotalHuileVenduClientEnCompte(0);
//        fiche.getCaisses().forEach(c -> {
//            double aRendreCarburant = 0;
//            double aRendreHuile = 0;
//            //Huile
//            aRendreHuile = totalVenteHuilePompiste.get(c.getEmployee().getId()) -
//                    totalVenteHuilePompisteClientEncompte.get(c.getEmployee().getId());
//
//            fiche.setTotalHuileVenduEspeces(
//                    fiche.getTotalHuileVenduEspeces() + totalVenteHuilePompisteEspece.get(c.getEmployee().getId())
//            );
//
//            fiche.setTotalHuileVenduCarte_Fidelite(
//                    fiche.getTotalHuileVenduCarte_Fidelite() + totalVenteHuilePompisteCarteFidelite.get(c.getEmployee().getId())
//            );
//
//            fiche.setTotalHuileVenduCarte_Guichet(
//                    fiche.getTotalHuileVenduCarte_Guichet() + totalVenteHuilePompisteCarteGuichet.get(c.getEmployee().getId())
//            );
//
//            fiche.setTotalHuileVenduCheque(
//                    fiche.getTotalHuileVenduCheque() + totalVenteHuilePompisteCheque.get(c.getEmployee().getId())
//            );
//
//            fiche.setTotalHuileVenduVingnette(
//                    fiche.getTotalHuileVenduVingnette() + totalVenteHuilePompisteVignette.get(c.getEmployee().getId())
//            );
//
//            fiche.setTotalHuileVenduClientEnCompte(
//                    fiche.getTotalHuileVenduClientEnCompte() + totalVenteHuilePompisteClientEncompte.get(c.getEmployee().getId())
//            );
//            fiche.setTotalHuile(
//                    fiche.getTotalHuile() + totalVenteHuilePompiste.get(c.getEmployee().getId())
//            );
//            //Huile
//            //carburant
//            aRendreCarburant = totalVenteCarburantPompiste.get(c.getEmployee().getId()) -
//                    totalVenteCarburantPompisteClientEncompte.get(c.getEmployee().getId());
//            //carburant
//            c.setARendre(aRendreHuile + aRendreCarburant);
//            c.setReste(c.getRendu() - c.getARendre());
//            caisseRepo.save(CoreMapper.INSTANCE.fromCaisseDTO(c));
//        });
//
//        fiche.setTotalCarburantVenduEspeces(
//                fiche.getTotalCarburantVendu() -
//                        (fiche.getTotalCarburantVenduCarte_Guichet()
//                                + fiche.getTotalCarburantVenduCarte_Fidelite()
//                                + fiche.getTotalCarburantVenduCheque()
//                                + fiche.getTotalCarburantVenduVingnette()
//                                + fiche.getTotalCarburantVenduClientEnCompte()
//                        )
//        );


}
