package org.arinfo.easystation.features.core.entities;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Vignette {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String NULERO_BON;//
    private String DATE_BON;
    private String MATRICULE;
    private String KILOMETRAGE;
    private String PRODUIT;
    private Double QUANTITE;
    private Double PRIX_UNITAIRE;//via bd
    private Double MONTANT_BRUT;
    private Double REMISE;//variable selon me code produit
    private Double MONTANT_NET;
    private Double MONTANT_VIGNETTE;
    private Boolean factured;
    private Boolean avecTimber;
    //TODO CLIENT
    //private Client client;

}
