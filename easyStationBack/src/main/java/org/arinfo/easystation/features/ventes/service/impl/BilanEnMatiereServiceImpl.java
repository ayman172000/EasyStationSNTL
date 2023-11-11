package org.arinfo.easystation.features.ventes.service.impl;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.core.mapper.CoreMapper;
import org.arinfo.easystation.features.gestionCarburant.dto.BilanEnMatiereDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.BilanEnMatiere;
import org.arinfo.easystation.features.gestionCarburant.entities.Reservoir;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.features.gestionCarburant.repository.BilanEnMatiereRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.ReservoirRepo;
import org.arinfo.easystation.features.ventes.service.BilanEnMatiereService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class BilanEnMatiereServiceImpl implements BilanEnMatiereService {
    ReservoirRepo reservoirRepo;
    BilanEnMatiereRepo repo;
    @Override
    public BilanEnMatiereDTO saveBilan(Long reservoirId, Double qntReel, Double qntTheorique) throws GestionCarburantException {

        Reservoir reservoir = reservoirRepo.findById(reservoirId).orElse(null);
        if(reservoir==null)
            throw new GestionCarburantException("reservoir not found");
        BilanEnMatiere bilanEnMatiere=new BilanEnMatiere();
        bilanEnMatiere.setDate(new Date());
        bilanEnMatiere.setQuantiteReel(qntReel);
        bilanEnMatiere.setQuantitetheorique(reservoir.getQuantiteTheorique());
        bilanEnMatiere.setEcart(qntReel-(reservoir.getQuantiteTheorique()));
        bilanEnMatiere.setIndexer(false);
        bilanEnMatiere.setReservoir(reservoir);
        //reservoir.setQuantiteTheorique(qntTheorique);
        reservoir.setQuantiteRell(qntReel);
        reservoirRepo.save(reservoir);
        BilanEnMatiere save = repo.save(bilanEnMatiere);
        return CoreMapper.INSTANCE.fromBilan(save);
    }

    @Override
    public BilanEnMatiereDTO updateBilan(BilanEnMatiereDTO bilanEnMatiereDTO) {
        return null;
    }

    @Override
    public List<BilanEnMatiereDTO> getAllByIndexer()
    {
       return CoreMapper.INSTANCE.fromBilan(repo.findAllByIndexer(false));
    }

    @Override
    public BilanEnMatiereDTO setIndexer(Long bilanId)
    {
        BilanEnMatiere bilanEnMatiere = repo.findById(bilanId).orElse(null);
        if(bilanEnMatiere==null)
        {
            throw new RuntimeException("bilan not found");
        }
        bilanEnMatiere.setIndexer(true);
        BilanEnMatiere save = repo.save(bilanEnMatiere);
        return CoreMapper.INSTANCE.fromBilan(save);
    }
}
