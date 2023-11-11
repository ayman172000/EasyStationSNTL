package org.arinfo.easystation.features.gestionCarburant.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.PompeDTO;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CarburantPaginationDTO {
    private List<CarburantDTO> content;
    private int totalPages;
    private int totalElements;
    private int size;
    private int number;
    private boolean first;
    private boolean last;

}
