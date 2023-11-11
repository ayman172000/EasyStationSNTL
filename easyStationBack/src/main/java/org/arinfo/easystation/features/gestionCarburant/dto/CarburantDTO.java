package org.arinfo.easystation.features.gestionCarburant.dto;


import lombok.*;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.gestionCarburant.enums.TypeCarburant;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Builder
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CarburantDTO extends ProductDTO {
    @Enumerated(EnumType.STRING)
    private TypeCarburant typeCarburant;
}
