package org.arinfo.easystation.features.hr.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Employee;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompteEmploye {
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long compteId;
    private double credit;
    private double debit;
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employee;
    @OneToMany(mappedBy = "operationId")
    private List<OperationCompteEmploye> operationComptesEmployes=new ArrayList<>();

}
