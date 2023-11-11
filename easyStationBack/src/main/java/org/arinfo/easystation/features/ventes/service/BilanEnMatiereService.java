package org.arinfo.easystation.features.ventes.service;

import org.arinfo.easystation.features.gestionCarburant.dto.BilanEnMatiereDTO;
import org.arinfo.easystation.features.gestionCarburant.exception.GestionCarburantException;

import java.util.List;

public interface BilanEnMatiereService {
    BilanEnMatiereDTO saveBilan(Long reservoirId, Double qntReel, Double qntTheorique) throws GestionCarburantException;

    BilanEnMatiereDTO updateBilan(BilanEnMatiereDTO bilanEnMatiereDTO);

    List<BilanEnMatiereDTO> getAllByIndexer();

    BilanEnMatiereDTO setIndexer(Long bilanId);
}
