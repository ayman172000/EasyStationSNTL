package org.arinfo.easystation.features.gestionCarburant.dto;


import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ReservoirDTO {
    private Long reservoirId;
    private String nom;
    private double capacite;
    private double quantiteTheorique;
    private double quantiteRell;
    private CarburantDTO carburant;
}
