package org.arinfo.easystation.features.hr.mapper;

import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.hr.dto.CompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.OperationCompteEmployeDTO;
import org.arinfo.easystation.features.hr.entities.CompteEmploye;
import org.arinfo.easystation.features.hr.entities.OperationCompteEmploye;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface HRMapper {
    HRMapper INSTANCE = Mappers.getMapper( HRMapper.class );
    CompteEmploye fromCompteEmplyeeDTO(CompteEmployeDTO compteEmployeDTO);
    List<CompteEmploye> fromCompteEmplyeeDTO(List<CompteEmployeDTO> compteEmployeDTO);
    CompteEmployeDTO fromCompteEmplyee(CompteEmploye compteEmploye);
    List<CompteEmployeDTO> fromCompteEmplyee(List<CompteEmploye> compteEmploye);

    OperationCompteEmploye fromOperationCompteEmployeDTO(OperationCompteEmployeDTO compteEmployeDTO);
    List<OperationCompteEmploye> fromOperationCompteEmployeDTO(List<OperationCompteEmployeDTO> compteEmployeDTO);
    OperationCompteEmployeDTO fromOperationCompteEmploye(OperationCompteEmploye compteEmploye);
    List<OperationCompteEmployeDTO> fromOperationCompteEmploye(List<OperationCompteEmploye> compteEmploye);

    Employee fromEmployeDTO(EmployeeDTO employeeDTO);
    List<Employee> fromEmployeDTO(List<EmployeeDTO> employeeDTO);
    EmployeeDTO fromEmploye(Employee employee);
    List<EmployeeDTO> fromEmploye(List<Employee> employee);

}
