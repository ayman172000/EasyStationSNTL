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
@Table(name = "POMPES")
public class Pompe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pompeId;
    @Column(unique = true)
    private String nom;
    private double indiceMecanique;
    private double indiceElectronique;
    private boolean melange;
    @ManyToOne
    private Ilot ilot;
    @ManyToOne
    private Reservoir reservoir;
    @OneToMany(mappedBy = "pompe")
    private List<SortiePompe> sortiePompes=new ArrayList<>();

}
