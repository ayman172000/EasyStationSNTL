package org.arinfo.easystation.features.gestionCarburant.dto.response;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class VenteByEmployee {
    private String nom;
    private String prenom;
    private Double total;
}
