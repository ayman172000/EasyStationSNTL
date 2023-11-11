package org.arinfo.easystation.features.gestionServiceAuto.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.ProductDTO;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HuileDTO extends ProductDTO {
    private String typeHuil;
}
