package org.arinfo.easystation.features.gestionServiceAuto.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ReglerOperationRequest {
    private String typePaiement;
    private Long compteId;
}
