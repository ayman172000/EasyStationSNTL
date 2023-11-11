package org.arinfo.easystation.features.gestionServiceAuto.dto;

import lombok.*;
import org.arinfo.easystation.features.core.dto.ProductDTO;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PieceRechangeDTO extends ProductDTO {
    private String typePiece;
}
