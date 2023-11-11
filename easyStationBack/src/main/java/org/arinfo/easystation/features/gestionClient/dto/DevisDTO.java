package org.arinfo.easystation.features.gestionClient.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.DetailsDevis;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class DevisDTO {
    private Long devisId;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private double totalApayer;
    private String totalApayerEnLettre;
    private ClientDTO client;
}
