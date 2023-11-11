package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SearchCommandeRequest {
    private Date dateCommande;
    private TypeCommande typeCommande;
    private String fournisseur;
    private EtatCommande etatCommande;
    private Long fourniseurId;
}
