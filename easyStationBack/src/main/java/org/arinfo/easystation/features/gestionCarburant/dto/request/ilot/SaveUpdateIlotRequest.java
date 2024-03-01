package org.arinfo.easystation.features.gestionCarburant.dto.request.ilot;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor@NoArgsConstructor
public class SaveUpdateIlotRequest {
    private String ilotName;
    private List<Long> pompeId;
}
