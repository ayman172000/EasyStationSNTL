package org.arinfo.easystation.features.analytics.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CompteClientPlafon {
    private String client;
    private Double plafon;
    private Double credit;
    private Double debit;
}
