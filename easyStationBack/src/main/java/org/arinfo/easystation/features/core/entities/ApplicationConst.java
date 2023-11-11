package org.arinfo.easystation.features.core.entities;


import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationConst {
    @Id
    private Long id;
    private String siege;
    private String rc;
    private String patente;
    private String cnss;
    private String compteBancaire;
    private String nom;
    private String addresse;
    @Lob
    private String logo;
    private String ice;
    private String identifinatFiscal;
    private String telephone;
    private String fixe;
    private float tauxTvaCarburant;
    private float tauxTvaService;
    private Float melange;
    private Long plafonRepture;
    private String cheminStockageFile;
    private String numeroAgrementSntl;
    private String nomAgrementSntl;
}
