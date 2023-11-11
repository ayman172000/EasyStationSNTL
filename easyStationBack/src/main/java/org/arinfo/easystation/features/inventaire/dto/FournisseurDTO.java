package org.arinfo.easystation.features.inventaire.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FournisseurDTO {
    private Long fournisseurId;
    private String nomComplet;
    private String ice;
    private String identifiantFiscal;
    private String RC;
    private String cnss;
    private String patente;
    private String tel;
    private String mail;
}
