package org.arinfo.easystation.features.gestionCarburant.Service.interfaces;

import org.arinfo.easystation.features.gestionCarburant.dto.request.ilot.SaveUpdateIlotRequest;
import org.arinfo.easystation.features.gestionCarburant.entities.Ilot;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;

import java.util.List;

public interface IlotService {
    Ilot saveIlot(SaveUpdateIlotRequest request);
    Ilot updateIlot(SaveUpdateIlotRequest request,Long ilotId) throws GestionCarburantException;
    void disabelIlot(Long ilotId) throws GestionCarburantException;
    List<Ilot> getAllIlot();
}
