package org.arinfo.easystation.features.gestionCarburant.Service.interfaces;

import org.arinfo.easystation.features.gestionCarburant.entities.PlaningPiste;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface PlaningService {
    PlaningPiste addPlaning(Date startDate,Date endDate);
    PlaningPiste schedule(Long planingId, List<Map<Long, Long>> pompisteIlot);
    void closePlaning(Long planingId);
}
