package org.arinfo.easystation.features.inventaire.dto.response;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StockResponse {
    private String designation;
    private String depot;
    private int qte;
}
