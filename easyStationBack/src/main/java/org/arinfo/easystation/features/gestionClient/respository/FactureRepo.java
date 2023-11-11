package org.arinfo.easystation.features.gestionClient.respository;



import org.arinfo.easystation.features.gestionClient.entities.Facture;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchDevisFactureRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;

public interface FactureRepo extends JpaRepository<Facture,Long> {
    @Query("select sum (f.total) from Facture f where f.typeFacture='CARBURANT'")
    double getTotalFactureCarburant();

    @Query("select sum (f.total) from Facture f where f.date between :d1 and :d2")
    double getTotalFacture(@Param("d1")Date d1,@Param("d2") Date d2);

    @Query("select f from Facture  f where f.operationService.OperationServiceId=:id")
    Facture findFactureByOperation(@Param("id") Long operationId);

    @Query("select f from Facture f where 1=1 " +
            "AND ( :#{#criteria.date} is null or f.date=:#{#criteria.date} ) " +
            "AND ( :#{#criteria.montant} is null or f.total=:#{#criteria.montant} ) " +
            "AND ( :#{#criteria.client} is null or f.client.nomComplet LIKE :#{#criteria.client} ) ")
    Page<Facture> search(Pageable pageable,@Param("criteria") SearchDevisFactureRequest request);
}
