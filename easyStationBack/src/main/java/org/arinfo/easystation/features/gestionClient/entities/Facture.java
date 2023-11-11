package org.arinfo.easystation.features.gestionClient.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long factureId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double total;
    private String totalEnLettre;
    private String typeFacture;
    private double tauxTVA;
    @ManyToOne
    private Client client;
    @ManyToOne
    private OperationService operationService;
    @OneToMany(mappedBy = "facture")
    private List<DetailsFacture> detailsFacures=new ArrayList<>();
}
