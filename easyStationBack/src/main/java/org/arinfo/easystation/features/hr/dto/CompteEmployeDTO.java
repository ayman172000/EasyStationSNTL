package org.arinfo.easystation.features.hr.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.entities.Employee;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompteEmployeDTO {
    private Long compteId;
    private double credit;
    private double debit;
    private EmployeeDTO employee;
}
