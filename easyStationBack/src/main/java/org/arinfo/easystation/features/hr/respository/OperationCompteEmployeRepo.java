package org.arinfo.easystation.features.hr.respository;



import org.arinfo.easystation.features.hr.entities.OperationCompteEmploye;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface OperationCompteEmployeRepo extends JpaRepository<OperationCompteEmploye,Long> {
    List<OperationCompteEmploye> findAllByIndexer(boolean flag);

    List<OperationCompteEmploye> findAllByCompteEmploye_CompteId(long id);

    void deleteAllByIndexer(Boolean indexer);

    @Query("select oc from OperationCompteEmploye oc " +
            "where oc.dateOperation between  :d1 and :d2 and oc.compteEmploye.compteId=:id")
    List<OperationCompteEmploye> getEtatClientByIntervale(@Param("d1") Date d1
            ,@Param("d2") Date d2
            ,@Param("id")long compteId);

}


