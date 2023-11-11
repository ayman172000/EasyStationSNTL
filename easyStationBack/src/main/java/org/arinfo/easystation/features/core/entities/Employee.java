package org.arinfo.easystation.features.core.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
//@DiscriminatorColumn(name = "Employee_type")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private double salary;
    @OneToMany(mappedBy = "employee")
    private List<VenteHuilePompiste> venteHuilePompistes=new ArrayList<>();
    @OneToMany
    private List<OperationCompte> operationComptes=new ArrayList<>();
}
