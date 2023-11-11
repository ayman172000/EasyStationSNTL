package org.arinfo.easystation.features.gestionServiceAuto.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.Voiture;
import org.arinfo.easystation.features.gestionServiceAuto.enums.EtatOperation;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class OperationService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long OperationServiceId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double totalApayer;
    private boolean indexer;
    private boolean factured;
    @ManyToOne
    private Voiture voiture;
    @Enumerated(EnumType.STRING)
    private EtatOperation etatOperation;
    @ManyToOne
    private Client client;
    @ManyToOne
    private  Operateur operateur;
    @OneToMany(mappedBy = "operationService")
    private List<DetailsOperationService> operationServiceList=new ArrayList<>();
    @ManyToOne
    private FicheVenteJour ficheVenteJour;




}
