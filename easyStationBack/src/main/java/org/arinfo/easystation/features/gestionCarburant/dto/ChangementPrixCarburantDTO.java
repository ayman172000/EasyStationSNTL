package org.arinfo.easystation.features.gestionCarburant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.Carburant;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class ChangementPrixCarburantDTO {
    private Long id;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private CarburantDTO carburant;
    private double lastPrice;
    private double curretPrice;
}
