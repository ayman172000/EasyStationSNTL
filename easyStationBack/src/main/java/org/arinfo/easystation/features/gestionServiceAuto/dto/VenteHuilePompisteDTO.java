package org.arinfo.easystation.features.gestionServiceAuto.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.dto.FicheVenteJourDTO;
import org.arinfo.easystation.features.core.dto.ProductDTO;
import org.arinfo.easystation.features.gestionClient.dto.CompteDTO;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class VenteHuilePompisteDTO {
    private long id;
    private Date date;
    private ProductDTO product;
    private Long quantite;
    private EmployeeDTO employee;
    private CompteDTO compte;
    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement;
    private boolean indexer;
    private FicheVenteJourDTO ficheVenteJour;
}
