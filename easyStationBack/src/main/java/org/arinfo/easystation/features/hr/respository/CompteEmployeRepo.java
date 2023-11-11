package org.arinfo.easystation.features.hr.respository;



import org.arinfo.easystation.features.hr.entities.CompteEmploye;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompteEmployeRepo extends JpaRepository<CompteEmploye,Long> {
    @Query("select e from Employee e where e.id=:id")
    List<CompteEmploye> findByEmployee_Id(@Param("id") long employeId);
}
