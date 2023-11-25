package org.arinfo.easystation.features.gestionClient.entities;


import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionClient.enums.CategorieVoiture;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Voiture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long voitureId;
    @Column(unique = true)
    private String matricule;
    @Column(unique = true)
    private String numeroChassis;
    private String model;
    private String marque;
    private long contourKilometrage;
    private CategorieVoiture categorieVoiture;
    private String carburant;
    private boolean isHybride;
    private int nombreCylindre;
    private int puissanceFiscale;
    @ManyToOne
    private Client client;
    @OneToMany(mappedBy = "voiture")
    private List<OperationService> operationServices=new ArrayList<>();
}
