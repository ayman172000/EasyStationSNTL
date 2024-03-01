package org.arinfo.easystation.features.gestionCarburant.Service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.GestionCarburantService;
import org.arinfo.easystation.features.gestionCarburant.Service.interfaces.IlotService;
import org.arinfo.easystation.features.gestionCarburant.dto.PompeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.ilot.SaveUpdateIlotRequest;
import org.arinfo.easystation.features.gestionCarburant.entities.Ilot;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;
import org.arinfo.easystation.features.gestionCarburant.mapper.CarburantMapper;
import org.arinfo.easystation.features.gestionCarburant.mapper.GestionCarburantMapper;
import org.arinfo.easystation.features.gestionCarburant.repository.IlotRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class IlotServiceImpl implements IlotService {
    private IlotRepo ilotRepo;
    private GestionCarburantService gestionCarburantService;
    @Override
    public Ilot saveIlot(SaveUpdateIlotRequest request) {
        Ilot ilot=new Ilot();
        ilot.setName(request.getIlotName());
        ilot.setPompes(new ArrayList<>());
        request.getPompeId().forEach(data->{
            try {
                PompeDTO pompe = gestionCarburantService.getPompe(data);
                ilot.getPompes().add(GestionCarburantMapper.INSTANCE.fromPompeDtoToPompe(pompe));
            } catch (GestionCarburantException e) {
                log.error(e.getMessage());
            }
        });
        return ilotRepo.save(ilot);
    }

    @Override
    public Ilot updateIlot(SaveUpdateIlotRequest request,Long ilotId) throws GestionCarburantException {
        Ilot ilot = ilotRepo.findById(ilotId).orElseThrow(() -> new GestionCarburantException("Ilot introuvables"));
        ilot.setName(request.getIlotName());
        if(ilot.getPompes().isEmpty() || ilot.getPompes()==null)
            ilot.setPompes(new ArrayList<>());
        request.getPompeId().forEach(data->{
            try {
                PompeDTO pompe = gestionCarburantService.getPompe(data);
                ilot.getPompes().add(GestionCarburantMapper.INSTANCE.fromPompeDtoToPompe(pompe));
            } catch (GestionCarburantException e) {
                log.error(e.getMessage());
            }
        });
        return ilotRepo.save(ilot);
    }

    @Override
    public void disabelIlot(Long ilotId) throws GestionCarburantException {
        ilotRepo.findById(ilotId).orElseThrow(() -> new GestionCarburantException("Ilot introuvables"));
        ilotRepo.deleteById(ilotId);
    }

    @Override
    public List<Ilot> getAllIlot() {
        return ilotRepo.findAll();
    }
}
