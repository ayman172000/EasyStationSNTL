package org.arinfo.easystation.features.hr.mapper;

import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.entities.Employee;

public interface EmployeeMapper {
    Employee fromEmployeeDTO(EmployeeDTO employeeDTO);
    EmployeeDTO fromEmployee(Employee employee);
}
