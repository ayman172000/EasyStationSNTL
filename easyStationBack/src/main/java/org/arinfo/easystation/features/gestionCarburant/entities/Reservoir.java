package org.arinfo.easystation.features.gestionCarburant.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Entity
public class Reservoir {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservoirId;
    @Column(unique = true)
    private String nom;
    private double capacite;
    private double quantiteTheorique;
    private double quantiteRell;
    @ManyToOne
    private Carburant carburant;
    @OneToMany(mappedBy = "pompeId")
    private List<Pompe> pompes;
    @OneToMany(mappedBy = "reservoir")
    private List<BilanEnMatiere> bilanEnMatieres=new ArrayList<>();
}
