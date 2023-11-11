package org.arinfo.easystation.features.inventaire.dto;

import lombok.Getter;
import org.arinfo.easystation.features.gestionServiceAuto.dto.PieceRechangeDTO;

@Getter
public class PieceRequest {
    private String nom;
    private double cout;
    private double prix;
    private String ref;
    private boolean service;
    private long fournisseurId;
}
