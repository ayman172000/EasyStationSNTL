package org.arinfo.easystation.features.gestionCarburant.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Caisse;
import org.arinfo.easystation.features.core.entities.Employee;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Entity
//@DiscriminatorValue("pompiste")
public class Pompiste extends Employee {
    @OneToMany(mappedBy = "pompistes")
    private List<SortiePompe> sortiePompes=new ArrayList<>();
    @OneToMany
    private List<Caisse> caisses;
}
