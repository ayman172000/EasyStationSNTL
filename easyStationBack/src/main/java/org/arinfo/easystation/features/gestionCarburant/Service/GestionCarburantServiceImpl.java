package org.arinfo.easystation.features.gestionCarburant.Service;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.core.repository.EmployeeRepo;
import org.arinfo.easystation.features.core.repository.ProduitRepo;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.dto.*;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SortiePompeSearchRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SaveCarburantRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest.SaveReservoirRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.request.reservoirRequest.UpdateReservoirRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.response.CarburantPaginationDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.response.ChangementPrixCarburantResponse;
import org.arinfo.easystation.features.gestionCarburant.dto.response.PompePaginationDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.*;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.features.gestionCarburant.mapper.CarburantMapper;
import org.arinfo.easystation.features.gestionCarburant.mapper.GestionCarburantMapper;
import org.arinfo.easystation.features.gestionCarburant.repository.*;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.features.hr.services.HRService;
import org.arinfo.easystation.features.inventaire.entities.Fournisseur;
import org.arinfo.easystation.features.inventaire.respository.FournisseurRepo;
import org.arinfo.easystation.utils.ObjectPagination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class GestionCarburantServiceImpl implements GestionCarburantService {
    private final VenteCarburantDirectRepo venteCarburantDirectRepo;
    private ReservoirRepo reservoirRepository;
    private CarburantRepo carburantRepository;
    private ProduitRepo produitRepo;
    private FournisseurRepo fournisseurRepository;
    private PompeRepo pompeReposityory;
    private SortiePompeRepo sortiePompeRepo;
    private EmployeeRepo pompisteRepo;
    private ApplicationRepo applicationRepo;
    private BilanEnMatiereRepo bilanEnMatiereRepo;
    private HRService serviecEmploye;
    private CarburantMapper carburantMapper;
    private ChangementPrixCarburantRepo changementPrixCarburantRepo;
    private final String TEXT_ERROR_RESERVOIR="Réservoir introuvables !!!";
    private final String TEXT_ERROR_CARBURANT="Carburant introuvables !!!";
    private final String TEXT_ERROR_FOURNISSEUR="Fournisseur introuvables !!!";
    private final String TEXT_ERROR_POMPE="Pompe introuvables !!!";
    private final String TEXT_ERROR_POMPISTE="Pompiste introuvables !!!";
    @Override
    public ReservoirDTO saveReservoir(SaveReservoirRequest request) throws GestionCarburantException {
        Optional<Carburant> carburant = carburantRepository.findById(request.getCarburantId());
        if(carburant.isPresent())
        {
            ReservoirDTO reservoirDTO= ReservoirDTO.builder()
                    .quantiteRell(0)
                    .quantiteTheorique(0)
                    .capacite(request.getCapacite())
                    .nom(request.getNom())
                    .carburant(GestionCarburantMapper.INSTANCE.fromCarburantToCarburantDTO(carburant.get()))
                    .build();
            Reservoir reservoirToSave = GestionCarburantMapper.INSTANCE.fromReservoirDTOToReservoir(reservoirDTO);
            reservoirToSave.setCarburant(carburant.get());
            Reservoir save = reservoirRepository.save(reservoirToSave);
            return GestionCarburantMapper.INSTANCE.fromReservoirToReservoirDTO(save);
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_CARBURANT);
        }
    }

    @Override
    public List<ReservoirDTO> getAllReservoir() {
        return GestionCarburantMapper.INSTANCE.fromReservoirToReservoirDTO(reservoirRepository.findAll());
    }

    @Override
    public ReservoirDTO getReservoirById(Long reservoirId) throws GestionCarburantException {
        Optional<Reservoir> resrvoir = reservoirRepository.findById(reservoirId);
        if(resrvoir.isPresent())
        {
            return GestionCarburantMapper.INSTANCE.fromReservoirToReservoirDTO(resrvoir.get());
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_RESERVOIR);
        }
    }

    @Override
    public List<ReservoirDTO> getAllReservoirByCarburant(Long carburantId) throws GestionCarburantException {
        Optional<Carburant> carburant = carburantRepository.findById(carburantId);
        if(carburant.isPresent())
        {
            return GestionCarburantMapper.INSTANCE.fromReservoirToReservoirDTO(
                    reservoirRepository.getAllreservoirByCarburant(carburantId)
            );
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_CARBURANT);
        }
    }

    @Override
    public ReservoirDTO updateReservoir(UpdateReservoirRequest request) throws GestionCarburantException {
        Optional<Reservoir> reservoir = reservoirRepository.findById(request.getReservoirId());
        if(reservoir.isPresent())
        {
            reservoir.get().setNom(request.getNom());
            reservoir.get().setCapacite(request.getCapacite());
            Reservoir save = reservoirRepository.save(reservoir.get());
            return GestionCarburantMapper.INSTANCE.fromReservoirToReservoirDTO(save);
        }
        else
            throw new GestionCarburantException("Reservoir not found");
    }

    @Override
    public void deleteReservoir(Long reservoirId) throws GestionCarburantException {
        Optional<Reservoir> reservoir = reservoirRepository.findById(reservoirId);
        if(reservoir.isPresent())
        {
            reservoirRepository.delete(reservoir.get());
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_RESERVOIR);
        }
    }

    @Override
    public CarburantDTO saveCarburant(SaveCarburantRequest request) throws GestionCarburantException {
        Optional<Fournisseur> fournisseur = fournisseurRepository.findById(request.getFournisseurId());
        if(fournisseur.isPresent())
        {
            Carburant carburant= new Carburant();
            carburant.setTypeCarburant(request.getTypeCarburant());
            carburant.setService(false);
            carburant.setCout(request.getCout());
            carburant.setPrix(request.getPrix());
            carburant.setRef(request.getRef());
            carburant.setNom(request.getNom());
            carburant.setRemiseSntl(request.getRemiseSntl());
            carburant.setCodeSntl(request.getCodeSntl());
            Carburant save = carburantRepository.save(carburant);
            return carburantMapper.fromCarburant(save);
        }
        else
            throw new GestionCarburantException(TEXT_ERROR_FOURNISSEUR);
    }

    @Override
    public CarburantDTO updateCarburant(CarburantDTO carburantDTO) throws GestionCarburantException {
        Optional<Carburant> carburant = carburantRepository.findById(carburantDTO.getIdProduit());
        if(carburant.isPresent())
        {
            return carburantMapper.fromCarburant(carburantRepository.save(carburantMapper.fromCarburantDTO(carburantDTO)));
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_CARBURANT);
        }
    }

    @Override
    public CarburantPaginationDTO getListCarburant(int page,int size, String sortDirection, String sortBy, SearchCarburantDTO request) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Carburant> all = carburantRepository.serach(pageable,request);
        CarburantPaginationDTO paginationDTO=new CarburantPaginationDTO();
        List<CarburantDTO> list=new ArrayList<>();
        all.getContent().forEach(data->{
            if(data instanceof Carburant)
            {
                CarburantDTO temp=new CarburantDTO();
                temp.setIdProduit(data.getIdProduit());
                temp.setTypeCarburant(((Carburant) data).getTypeCarburant());
                temp.setService(data.isService());
                temp.setRef(data.getRef());
                temp.setPrix(data.getPrix());
                temp.setCout(data.getCout());
                temp.setNom(data.getNom());
                list.add(temp);
            }
        });
        paginationDTO.setContent(list);
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public List<CarburantDTO> getAllCarburant() {
        List<CarburantDTO> list=new ArrayList<>();
         carburantRepository.findAll().forEach(data -> {
            CarburantDTO temp=new CarburantDTO();
            temp.setIdProduit(data.getIdProduit());
            temp.setTypeCarburant(((Carburant) data).getTypeCarburant());
            temp.setService(data.isService());
            temp.setRef(data.getRef());
            temp.setPrix(data.getPrix());
            temp.setCout(data.getCout());
            temp.setNom(data.getNom());
            list.add(temp);
        });
         return list;
    }

    @Override
    public void deleteCarburant(Long carburantId) throws GestionCarburantException {
        Optional<Product> carburant = produitRepo.findById(carburantId);
        if(carburant.isPresent())
        {
            produitRepo.delete(carburant.get());
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_CARBURANT);
        }
    }

    @Override
    public CarburantDTO getCarburant(Long carburantId) throws GestionCarburantException {
        Optional<Carburant> carburant = carburantRepository.findById(carburantId);
        if(carburant.isPresent())
        {
            return GestionCarburantMapper.INSTANCE.fromCarburantToCarburantDTO(carburant.get());
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_CARBURANT);
        }
    }

    @Override
    public PompeDTO savePompe(String nom, double indice ,double indiceMecanique, boolean melange,Long reservoirId) throws GestionCarburantException {
        log.info("save new pompe");
        Reservoir reservoir = reservoirRepository.findById(reservoirId).orElse(null);
        if(reservoir==null)
            throw new GestionCarburantException("reservoir not found");
        PompeDTO pompeDTO=new PompeDTO();
        pompeDTO.setNom(nom);
        pompeDTO.setIndiceElectronique(indice);
        pompeDTO.setIndiceMecanique(indiceMecanique);
        pompeDTO.setReservoir(GestionCarburantMapper.INSTANCE.fromReservoirToReservoirDTO(reservoir));
        pompeDTO.setMelange(melange);
        Pompe save = pompeReposityory.save(GestionCarburantMapper.INSTANCE.fromPompeDtoToPompe(pompeDTO));
        return GestionCarburantMapper.INSTANCE.fromPompeToPompeDto(save);
    }




    @Override
    public PompeDTO getPompe(Long pompeId) throws GestionCarburantException {
        Pompe pompe= pompeReposityory.findById(pompeId).orElse(null);
        if(pompe==null)
            throw new GestionCarburantException(TEXT_ERROR_POMPE);
        return GestionCarburantMapper.INSTANCE.fromPompeToPompeDto(pompe);
    }

    @Override
    public PompePaginationDTO getListPompe(int page, int size, String sortDirection, String sortBy,SearchPompeDTO searchPompeDTO) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<Pompe> allPompe = pompeReposityory.searchPompes(searchPompeDTO,
                pageable);
        PompePaginationDTO paginationDTO=new PompePaginationDTO();
        paginationDTO.setContent(GestionCarburantMapper.INSTANCE.fromPompeToPompeDto(allPompe.getContent()));
        paginationDTO.setNumber(allPompe.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(allPompe.getTotalPages());
        paginationDTO.setTotalElements(allPompe.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (allPompe.getTotalPages()-1))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public void deletePompe(Long pompeId) throws GestionCarburantException{
        Pompe pompe=pompeReposityory.findById(pompeId).orElse(null);
        if(pompe==null)
            throw new GestionCarburantException("Pompe not found");
        pompeReposityory.deleteById(pompeId);
    }

    @Override
    public PompeDTO updatePompe(PompeDTO pompeDTO) throws GestionCarburantException {
        Optional<Pompe> pompe = pompeReposityory.findById(pompeDTO.getPompeId());
        if(pompe.isPresent())
        {
            Pompe save = pompeReposityory.save(GestionCarburantMapper.INSTANCE.INSTANCE.fromPompeDtoToPompe(pompeDTO));
            return GestionCarburantMapper.INSTANCE.fromPompeToPompeDto(save);
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_POMPE);
        }
    }

    @Override
    public PompisteDTO savePompiste(PompisteDTO pompisteDTO) throws  HRException {
        Pompiste pompiste=GestionCarburantMapper.INSTANCE.fromPompisteDtoToPompiste(pompisteDTO);
        log.info("save new pompiste");
        Pompiste SavedPompiste= pompisteRepo.save(pompiste);
        serviecEmploye.saveAccountEmploye(SavedPompiste.getId());
        return GestionCarburantMapper.INSTANCE.fromPompisteToPompisteDto(SavedPompiste);
    }

    @Override
    public PompisteDTO updatePompiste(PompisteDTO pompisteDTO) throws GestionCarburantException {
        Optional<Pompe> pompiste = pompeReposityory.findById(pompisteDTO.getId());
        if(pompiste.isPresent())
        {
            Pompiste save = pompisteRepo.save(GestionCarburantMapper.INSTANCE.fromPompisteDtoToPompiste(pompisteDTO));
            return GestionCarburantMapper.INSTANCE.fromPompisteToPompisteDto(save);
        }
        else
        {
            throw new GestionCarburantException(TEXT_ERROR_POMPISTE);
        }
    }



    @Override
    public List<PompisteDTO> getListPompistes() {
        List<Employee> pompistes=pompisteRepo.findAll();
        List<Pompiste> list=new ArrayList<>();
        for (Employee p : pompistes)
        {
            if(p instanceof Pompiste)
                list.add((Pompiste) p);
        }
        List<PompisteDTO> collect = list.stream().map(pom -> {
            return GestionCarburantMapper.INSTANCE.fromPompisteToPompisteDto(pom);
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public PompisteDTO getPompiste(Long pompisteId) throws GestionCarburantException {
        Pompiste pompiste= (Pompiste) pompisteRepo.findById(pompisteId).orElseThrow(()->new GestionCarburantException(TEXT_ERROR_POMPISTE));
        return GestionCarburantMapper.INSTANCE.fromPompisteToPompisteDto(pompiste);
    }

    @Override
    public List<SortiePompeDTO> getSortieByDate(Date date,Long pompisteId) throws GestionCarburantException {
        if(pompisteRepo.findById(pompisteId)==null)
            throw new GestionCarburantException(TEXT_ERROR_POMPISTE);
        return GestionCarburantMapper.INSTANCE.fromSortiPompe(sortiePompeRepo.getSortiePompeByDate(date,pompisteId));
    }

    @Override
    public ObjectPagination<SortiePompeDTO> getAllSortiePompe(int page, int size, String sortBy,String sortDirection,SortiePompeSearchRequest request) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        Page<SortiePompe> all = sortiePompeRepo.search(request,pageable);
        ObjectPagination<SortiePompeDTO> paginationDTO=new ObjectPagination<>();
        paginationDTO.setContent(GestionCarburantMapper.INSTANCE.fromSortiPompe(all.getContent()));
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()-1))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Transactional
    @Override
    public SortiePompeDTO saveSortiePompeDto(Long pompeId,
                                             Long pompisteId,
                                             double indice,
                                             double indiceMeca) throws GestionCarburantException{
        Pompiste pompiste= (Pompiste) pompisteRepo.findById(pompisteId).orElse(null);
        if(pompiste==null)
            throw new GestionCarburantException(TEXT_ERROR_POMPISTE);
        Pompe pompe=pompeReposityory.findById(pompeId).orElse(null);
        if(pompe==null)
            throw new GestionCarburantException(TEXT_ERROR_POMPE);
        if(pompe.getIndiceElectronique()>indice)
            throw new GestionCarburantException("pompe:"+pompeId+" indice inferieur a l'ancien indice:"+indice+" an:"+pompe.getIndiceElectronique());
        if((pompe.getReservoir().getQuantiteTheorique())-(indice-pompe.getIndiceElectronique())<0)
            throw new GestionCarburantException("quantite vendue sup a la quantite stocke pour reservoir:"+pompe.getReservoir().getNom());
        SortiePompe sortiePompe=new SortiePompe();
        sortiePompe.setPompe(pompe);
        sortiePompe.setPompistes(pompiste);
        sortiePompe.setLastIndex(pompe.getIndiceElectronique());
        sortiePompe.setCurentIndex(indice);
        sortiePompe.setDate(new Date());
        sortiePompe.setTotalVendueEnDh(
                (indice-pompe.getIndiceElectronique())*pompe.getReservoir().getCarburant().getPrix());
        sortiePompe.setTotalVendueEnLitre(
                indice-pompe.getIndiceElectronique());
        pompe.setIndiceElectronique(indice);
        pompe.setIndiceMecanique(indiceMeca);
        pompe.getReservoir().setQuantiteTheorique(
                (pompe.getReservoir().getQuantiteTheorique())-sortiePompe.getTotalVendueEnLitre());
        if(pompe.isMelange())
        {
            sortiePompe.setTotalVendueEnDh(sortiePompe.getTotalVendueEnDh()+(sortiePompe.getTotalVendueEnLitre()*applicationRepo.getAdditionMelange().orElse(5.0)));
        }
        pompeReposityory.save(pompe);
        sortiePompe.setIndexer(false);
        SortiePompe savedSortie= sortiePompeRepo.save(sortiePompe);
        return GestionCarburantMapper.INSTANCE.fromSortiPompe(savedSortie);
    }


    @Override
    public BilanEnMatiereDTO saveBilan(Long reservoirId, Double qntReel, Double qntTheorique) throws GestionCarburantException {

        Reservoir reservoir = reservoirRepository.findById(reservoirId).orElse(null);
        if(reservoir==null)
            throw new GestionCarburantException(TEXT_ERROR_RESERVOIR);
        BilanEnMatiere bilanEnMatiere=new BilanEnMatiere();
        bilanEnMatiere.setDate(new Date());
        bilanEnMatiere.setQuantiteReel(qntReel);
        bilanEnMatiere.setQuantitetheorique(reservoir.getQuantiteTheorique());
        bilanEnMatiere.setEcart(qntReel-(reservoir.getQuantiteTheorique()));
        bilanEnMatiere.setIndexer(false);
        bilanEnMatiere.setReservoir(reservoir);
        //reservoir.setQuantiteTheorique(qntTheorique);
        reservoir.setQuantiteRell(qntReel);
        reservoirRepository.save(reservoir);
        BilanEnMatiere save = bilanEnMatiereRepo.save(bilanEnMatiere);
        return GestionCarburantMapper.INSTANCE.fromBIlan(save);
    }

    @Override
    public List<PompeDTO> getAllPompe() {
        return GestionCarburantMapper.INSTANCE.fromPompeToPompeDto(pompeReposityory.findAll());
    }

    @Override
    public SortiePompeDTO setIndexer(Long id) throws GestionCarburantException {
        SortiePompe sortiePompe = sortiePompeRepo.findById(id).orElse(null);
        if(sortiePompe==null)
            throw new GestionCarburantException("sortie pompe not found Exception");
        sortiePompe.setIndexer(!sortiePompe.isIndexer());
        SortiePompe save = sortiePompeRepo.save(sortiePompe);
        return GestionCarburantMapper.INSTANCE.fromSortiPompe(save);
    }

    @Override
    public List<SortiePompeDTO> getAllByIndexer()
    {
        List<SortiePompeDTO> collect = sortiePompeRepo.findAllByIndexer(false).stream().map(sp -> {
            return GestionCarburantMapper.INSTANCE.fromSortiPompe(sp);
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public ChangementPrixCarburantDTO saveChangement(Long carburantId, double price) throws GestionCarburantException {
        Carburant carburant = carburantRepository.findById(carburantId).orElse(null);
        if(carburant==null)
            throw new GestionCarburantException("carburant not found");
        ChangementPrixCarburant changementPrixCarburant=new ChangementPrixCarburant();
        changementPrixCarburant.setDate(new Date());
        changementPrixCarburant.setCarburant(carburant);
        changementPrixCarburant.setLastPrice(carburant.getPrix());
        changementPrixCarburant.setCurretPrice(price);
        carburant.setPrix(price);
        carburantRepository.save(carburant);
        ChangementPrixCarburant save = changementPrixCarburantRepo.save(changementPrixCarburant);
        return carburantMapper.fromChangementPrixCarburant(save);
    }

    @Override
    public List<ChangementPrixCarburantResponse> getAllChangementPrix() {
        return changementPrixCarburantRepo.findAll().stream().map(data -> {
            return ChangementPrixCarburantResponse.builder()
                    .curretPrice(data.getCurretPrice())
                    .lastPrice(data.getLastPrice())
                    .date(data.getDate())
                    .carburant(data.getCarburant().getNom())
                    .build();
        }).collect(Collectors.toList());
    }
}



