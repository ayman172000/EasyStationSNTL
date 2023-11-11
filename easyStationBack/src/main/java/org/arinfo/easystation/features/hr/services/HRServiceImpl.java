package org.arinfo.easystation.features.hr.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.features.core.dto.EmployeeDTO;
import org.arinfo.easystation.features.core.entities.Employee;
import org.arinfo.easystation.features.core.repository.EmployeeRepo;
import org.arinfo.easystation.features.gestionCarburant.dto.PompisteDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.Pompiste;
import org.arinfo.easystation.features.gestionClient.enums.typeOperationDC;
import org.arinfo.easystation.features.gestionServiceAuto.dto.OperateurDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.Operateur;
import org.arinfo.easystation.features.gestionServiceAuto.mapper.GestionServiceAutoMapper;
import org.arinfo.easystation.features.hr.dto.CompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.OperationCompteEmployeDTO;
import org.arinfo.easystation.features.hr.dto.request.SearchEmployeDTO;
import org.arinfo.easystation.features.hr.dto.response.EmployeePagination;
import org.arinfo.easystation.features.hr.entities.CompteEmploye;
import org.arinfo.easystation.features.hr.entities.OperationCompteEmploye;
import org.arinfo.easystation.features.hr.exceptions.HRException;
import org.arinfo.easystation.features.hr.mapper.EmployeeMapper;
import org.arinfo.easystation.features.hr.mapper.HRMapper;
import org.arinfo.easystation.features.hr.respository.CompteEmployeRepo;
import org.arinfo.easystation.features.hr.respository.OperateurRepo;
import org.arinfo.easystation.features.hr.respository.OperationCompteEmployeRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class HRServiceImpl implements HRService {
    private CompteEmployeRepo compteEmployeRepo;
    private EmployeeRepo employeeRepo;
    private OperateurRepo operateurRepo;

    private OperationCompteEmployeRepo operationCompteEmployeRepo;
    private EmployeeMapper employeeMapper;
    private final String TEXT_ERROR_COMPTE_EMPLOYE="Compte employée introuvables !!!";
    private final String TEXT_ERROR_EMPLOYE="Employée introuvables !!!";
    @Override
    public CompteEmployeDTO getCompteEmploye(long CompteId) throws HRException {
        CompteEmploye compteEmploye = compteEmployeRepo.findById(CompteId).orElse(null);
        if(compteEmploye==null)
            throw new HRException(TEXT_ERROR_COMPTE_EMPLOYE);
        return HRMapper.INSTANCE.fromCompteEmplyee(compteEmploye);
    }

    @Override
    public CompteEmployeDTO saveAccountEmploye(long req) throws HRException {
        Employee employee = employeeRepo.findById(req).orElse(null);
        if(employee==null)
            throw new HRException(TEXT_ERROR_EMPLOYE);
        CompteEmploye compteEmploye=new CompteEmploye();
        compteEmploye.setCompteId(req);
        compteEmploye.setEmployee(employee);
        CompteEmploye save = compteEmployeRepo.save(compteEmploye);
        return HRMapper.INSTANCE.fromCompteEmplyee(save);
    }

    @Override
    public List<CompteEmployeDTO> getAllAccountEmploye() {
        return HRMapper.INSTANCE.fromCompteEmplyee(compteEmployeRepo.findAll());
    }

    @Override
    public OperationCompteEmployeDTO debit(double montant, String description, Long compteId) throws HRException {
        CompteEmploye compte = compteEmployeRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new HRException(TEXT_ERROR_COMPTE_EMPLOYE);
        log.info("save debit operation");
        compte.setDebit(compte.getDebit()+montant);
        OperationCompteEmploye operationCompte=new OperationCompteEmploye();
        operationCompte.setDateOperation(new Date());
        operationCompte.setCompteEmploye(compte);
        operationCompte.setMontant(montant);
        operationCompte.setTypeOperation(typeOperationDC.DEBIT);
        operationCompte.setDescription(description);
        operationCompte.setIndexer(false);
        operationCompteEmployeRepo.save(operationCompte);
        compteEmployeRepo.save(compte);
        return HRMapper.INSTANCE.fromOperationCompteEmploye(operationCompte);
    }

    @Override
    public OperationCompteEmployeDTO credit(double montant, String description, Long compteId) throws HRException {
        CompteEmploye compte = compteEmployeRepo.findById(compteId).orElse(null);
        if(compte==null)
            throw new HRException(TEXT_ERROR_COMPTE_EMPLOYE);
        log.info("save credit operation");
        compte.setCredit(compte.getCredit()+montant);
        OperationCompteEmploye operationCompte=new OperationCompteEmploye();
        operationCompte.setDateOperation(new Date());
        operationCompte.setCompteEmploye(compte);
        operationCompte.setMontant(montant);
        operationCompte.setTypeOperation(typeOperationDC.CREDIT);
        operationCompte.setDescription(description);
        operationCompte.setIndexer(false);
        operationCompteEmployeRepo.save(operationCompte);
        compteEmployeRepo.save(compte);
        return HRMapper.INSTANCE.fromOperationCompteEmploye(operationCompte);
    }

    @Override
    public List<EmployeeDTO> getAllEmploye() {

        List<EmployeeDTO> collect = employeeRepo.findAll().stream().map(data -> {
            return employeeMapper.fromEmployee(data);
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public List<OperationCompteEmployeDTO> getHistory(Long id) throws HRException {
        CompteEmploye compteEmploye = compteEmployeRepo.findById(id).orElse(null);
        if(compteEmploye==null)
            throw new HRException(TEXT_ERROR_COMPTE_EMPLOYE);
        return HRMapper.INSTANCE.fromOperationCompteEmploye(operationCompteEmployeRepo.findAllByCompteEmploye_CompteId(id));
    }

    @Override
    public List<OperationCompteEmployeDTO> getEtatCompte(Date debut, Date fin, long compteId) throws HRException {
        CompteEmploye compteEmploye = compteEmployeRepo.findById(compteId).orElse(null);
        if(compteEmploye==null)
            throw new HRException(TEXT_ERROR_COMPTE_EMPLOYE);
        return HRMapper.INSTANCE.fromOperationCompteEmploye( this.operationCompteEmployeRepo.getEtatClientByIntervale(debut, fin, compteId));
    }

    @Override
    public EmployeeDTO saveEmploye(EmployeeDTO employeeDTO) {
        Employee save = employeeRepo.save(HRMapper.INSTANCE.fromEmployeDTO(employeeDTO));
        return HRMapper.INSTANCE.fromEmploye(save);
    }

    @Override
    public EmployeePagination getAllEmploye(int page, int size, String sortDirection, String sortBy) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        EmployeePagination paginationDTO=new EmployeePagination();
        Page<Employee> all = employeeRepo.findAll(pageable);
        List<EmployeeDTO> collect = all.getContent().stream().map(data -> {
            return employeeMapper.fromEmployee(data);
        }).collect(Collectors.toList());
        paginationDTO.setContent(collect);
        paginationDTO.setSize(all.getSize());
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public EmployeePagination getAllPompiste(int page, int size, String sortDirection, String sortBy, SearchEmployeDTO searchEmployeDTO) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        EmployeePagination paginationDTO=new EmployeePagination();
        Page<Employee> all = employeeRepo.findAll(pageable);
        for (Employee e:all.getContent())
        {
            if(e instanceof Pompiste)
            {
                paginationDTO.getContent().add(employeeMapper.fromEmployee(e));
            }
        }
        paginationDTO.setSize(all.getSize());
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public EmployeePagination getAllOperateur(int page, int size, String sortDirection, String sortBy) {
        List<Sort.Order> sorts= new ArrayList<>();
        sorts.add(new Sort.Order(Sort.Direction.valueOf(sortDirection),sortBy));
        Pageable pageable = PageRequest.of(page, size,Sort.by(sorts));
        EmployeePagination paginationDTO=new EmployeePagination();
        Page<Employee> all = employeeRepo.findAll(pageable);
        List<EmployeeDTO> tempList=new ArrayList<>();
        for (Employee e:all.getContent())
        {
            if(e instanceof Pompiste)
            {
            }
            else {
                tempList.add(employeeMapper.fromEmployee(e));
            }
        }
        paginationDTO.setContent(tempList);
        paginationDTO.setSize(all.getSize());
        paginationDTO.setNumber(all.getNumber());
        paginationDTO.setSize(size);
        paginationDTO.setTotalPages(all.getTotalPages());
        paginationDTO.setTotalElements(all.getNumberOfElements());
        if(page == 0)
        {
            paginationDTO.setFirst(true);
        }
        else if(page == (all.getTotalPages()))
        {
            paginationDTO.setLast(true);
        }
        return paginationDTO;
    }

    @Override
    public OperationCompteEmployeDTO setIndexer(Long operationId)
    {
        OperationCompteEmploye operationCompteEmploye = operationCompteEmployeRepo.findById(operationId).orElse(null);
        if(operationCompteEmploye==null)
            throw new RuntimeException("operation not found");
        operationCompteEmploye.setIndexer(true);
        OperationCompteEmploye save = operationCompteEmployeRepo.save(operationCompteEmploye);
        return HRMapper.INSTANCE.fromOperationCompteEmploye(save);
    }
}
