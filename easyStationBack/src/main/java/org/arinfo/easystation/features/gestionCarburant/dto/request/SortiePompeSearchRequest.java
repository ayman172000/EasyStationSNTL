package org.arinfo.easystation.features.gestionCarburant.dto.request;

import lombok.*;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SortiePompeSearchRequest {
    private Date date;
    private Double lastIndex;
    private Double curentIndex;
    private Double totalVendueEnLitre;
    private Double totalVendueEnDh;
    private String pompe;
    private String carburant;
    private String pompistes;
}
