package org.arinfo.easystation.features.inventaire.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.inventaire.entities.Stock;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepotDTO {
    private Long depotId;
    private String address;
}
