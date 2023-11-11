package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.Getter;

@Getter
public class DetailsDepotageReq {
    private Long commandId;
    private String factureN;
    private String livraissonN;
    private String matCam;
    private String matChauf;
    private String transport;
    private String description;
}
