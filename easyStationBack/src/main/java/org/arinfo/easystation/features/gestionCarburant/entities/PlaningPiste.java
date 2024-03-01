package org.arinfo.easystation.features.gestionCarburant.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PlaningPiste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date startDate;
    private Date EndDate;
    @OneToMany(mappedBy = "planingPiste")
    private List<DetailsPlaning> detailsPlanings;
}
