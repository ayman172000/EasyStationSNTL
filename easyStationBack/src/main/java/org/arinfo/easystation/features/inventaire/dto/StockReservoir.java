package org.arinfo.easystation.features.inventaire.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StockReservoir {
    private Long id;
    private String addres;
    private double qte;
    private double capacite;
    private String nom;
}
