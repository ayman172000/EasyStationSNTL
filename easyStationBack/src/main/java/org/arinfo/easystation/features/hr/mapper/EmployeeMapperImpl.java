package org.arinfo.easystation.features.hr.mapper;

import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.gestionCarburant.dto.PompisteDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.Pompiste;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperateurDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.Operateur;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapperImpl implements EmployeeMapper {
    @Override
    public Employee fromEmployeeDTO(EmployeeDTO employeeDTO) {
        Pompiste pompiste = null;
        Operateur operateur=null;
        if(employeeDTO instanceof PompisteDTO)
        {
            BeanUtils.copyProperties(employeeDTO,pompiste);
            return pompiste;
        }
        else
        {
            BeanUtils.copyProperties(employeeDTO,operateur);
            return operateur;
        }

    }

    @Override
    public EmployeeDTO fromEmployee(Employee employee) {
        PompisteDTO pompisteDTO = null;
        OperateurDTO operateurDTO=null;
        if(employee instanceof Pompiste)
        {
            pompisteDTO=new PompisteDTO();
            BeanUtils.copyProperties(employee,pompisteDTO);
            return pompisteDTO;
        }
        else
        {
            operateurDTO=new OperateurDTO();
            BeanUtils.copyProperties(employee,operateurDTO);
            return operateurDTO;
        }
    }
}
