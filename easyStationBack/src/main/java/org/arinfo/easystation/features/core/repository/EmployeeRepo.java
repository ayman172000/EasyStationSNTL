package org.arinfo.easystation.features.core.repository;

import org.arinfo.easystation.features.core.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Long> {
}
