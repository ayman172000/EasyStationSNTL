package org.arinfo.easystation.features.gestionServiceAuto.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Employee;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
//@DiscriminatorValue("OPERATEURS")
public class Operateur extends Employee {
    @OneToMany(mappedBy = "operateur")
    private List<OperationService> operationServiceList=new ArrayList<>();
}
