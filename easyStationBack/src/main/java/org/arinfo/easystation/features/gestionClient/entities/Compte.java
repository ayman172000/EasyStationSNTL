package org.arinfo.easystation.features.gestionClient.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Compte {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long compteId;
    private double credit;
    private double debit;
    private double plafon;
    //    @ManyToOne(fetch = FetchType.LAZY)
//    private Client client;
    @OneToOne
    private Client client;
    @OneToMany(mappedBy = "operationId")
    private List<OperationCompte> operationComptes = new ArrayList<>();
    @OneToMany
    private List<VenteHuilePompiste> venteHuilePompistes = new ArrayList<>();

}
