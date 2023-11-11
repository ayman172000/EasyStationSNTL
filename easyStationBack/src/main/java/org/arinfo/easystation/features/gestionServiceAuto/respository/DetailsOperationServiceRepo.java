package org.arinfo.easystation.features.gestionServiceAuto.respository;

import org.arinfo.easystation.features.gestionServiceAuto.entities.DetailsOperationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DetailsOperationServiceRepo extends JpaRepository<DetailsOperationService,Long> {

    @Query("select do from DetailsOperationService  do where do.operationService.OperationServiceId=:i")
    List<DetailsOperationService> findAllByOperationService_OperationServiceId(@Param("i") Long operationId);

    @Query("select do from DetailsOperationService  do where do.operationService.OperationServiceId=:i")
    List<DetailsOperationService> findAllByOperation(@Param("i") Long operationId);
}
