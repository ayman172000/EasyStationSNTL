package org.arinfo.easystation.features.core.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.entities.FicheVenteJour;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CaisseDTO {
    private Long caisseId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double rendu;
    private double aRendu;
    private double aRendre;
    private double reste;
    private EmployeeDTO employee;
    private FicheVenteJourDTO ficheVenteJour;
}
