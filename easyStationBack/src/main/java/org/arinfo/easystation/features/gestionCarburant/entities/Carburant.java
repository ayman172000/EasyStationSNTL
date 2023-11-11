package org.arinfo.easystation.features.gestionCarburant.entities;

import lombok.*;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.gestionCarburant.enums.TypeCarburant;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
//@DiscriminatorValue("CARBURANT")
public class Carburant extends Product {
    @Enumerated(EnumType.STRING)
    private TypeCarburant typeCarburant;
    @OneToMany(mappedBy = "reservoirId")
    private List<Reservoir> reservoirs;
    @OneToMany(mappedBy = "carburant")
    private List<ChangementPrixCarburant> changementPrixCarburants=new ArrayList<>();
}
