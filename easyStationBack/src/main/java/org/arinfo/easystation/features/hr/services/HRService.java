package org.arinfo.easystation.features.hr.services;

import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.hr.dto.CompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.OperationCompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.request.SearchEmployeDTO;
import org.arinfo.easystation.features.hr.dto.response.EmployeePagination;
import org.arinfo.easystation.features.hr.exceptions.HRException;

import java.util.Date;
import java.util.List;

public interface HRService {
    CompteEmployeDTO getCompteEmploye(long CompteId) throws HRException;
    CompteEmployeDTO saveAccountEmploye(long req) throws HRException;
    List<CompteEmployeDTO> getAllAccountEmploye();

    OperationCompteEmployeDTO debit(double montant, String description, Long employeId) throws HRException;
    OperationCompteEmployeDTO credit(double montant,String description,Long employeId) throws HRException;
    List<EmployeeDTO> getAllEmploye();
    List<OperationCompteEmployeDTO> getHistory(Long id) throws HRException;
    List<OperationCompteEmployeDTO> getEtatCompte(Date debut, Date fin, long compteId) throws HRException;

    EmployeeDTO saveEmploye(EmployeeDTO employeeDTO);
    EmployeePagination getAllEmploye(int page, int size, String sortDirection, String sortBy);
    EmployeePagination getAllPompiste(int page, int size, String sortDirection, String sortBy, SearchEmployeDTO searchEmployeDTO);
    EmployeePagination getAllOperateur(int page, int size, String sortDirection, String sortBy);

    OperationCompteEmployeDTO setIndexer(Long operationId);
}
