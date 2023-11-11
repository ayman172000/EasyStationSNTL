package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;

@AllArgsConstructor
@Getter
@Setter
public class CommandeByType {
    private TypeCommande type;
    private Long count;
}
