package org.arinfo.easystation.features.inventaire.entities;

import lombok.*;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;

import javax.persistence.*;
import java.util.Date;

//@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class OperationFournisseur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    private typeOperationDC type;
    private TypePaiement typePaiement;
    private Long fournisseurId;
    private double montant;
    /*private String livraissonN;
    private String matCam;
    private String matChauf;
    private String transport;
    private String description;*/
}
