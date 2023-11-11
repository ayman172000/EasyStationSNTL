
package org.arinfo.easystation.features.gestionClient.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompteDTO {
    private Long compteId;
    private double credit;
    private double debit;
    private double plafon;
    private ClientDTO client;
}
