package org.arinfo.easystation.features.gestionCarburant.dto;

import lombok.*;
import org.arinfo.easystation.features.gestionCarburant.entities.Pompe;
import org.arinfo.easystation.features.gestionCarburant.entities.Pompiste;
import org.springframework.format.annotation.DateTimeFormat;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

@Getter
@Builder
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SortiePompeDTO {
    private Long ids;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double lastIndex;
    private double curentIndex;
    private double totalVendueEnLitre;
    private double totalVendueEnDh;
    private PompeDTO pompe;
    private PompisteDTO pompistes;
    private boolean indexer;
}
