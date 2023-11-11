package org.arinfo.easystation.features.inventaire.dto.request;

import lombok.*;
import org.springframework.stereotype.Service;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SearchFournisseurDTO {
    private String nomComplet;
    private String ice;
    private String tel;
    private String mail;
}
