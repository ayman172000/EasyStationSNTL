package org.arinfo.easystation.features.core.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductDTO {
    private Long idProduit;
    private String nom;
    private double cout;
    private double prix;
    private double remiseSntl;
    private String codeSntl;
    private String ref;
    private boolean service;
}
