package org.arinfo.easystation.features.gestionCarburant.dto.response;

import lombok.*;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ChangementPrixCarburantResponse {
    private Date date;
    private String carburant;
    private double lastPrice;
    private double curretPrice;
}
