package org.arinfo.easystation.features.inventaire.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Depot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long depotId;
    private String address;
    @OneToMany(mappedBy = "depot")
    private List<Stock> stocks=new ArrayList<>();
}
