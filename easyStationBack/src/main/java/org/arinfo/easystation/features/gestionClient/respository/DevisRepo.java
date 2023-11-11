package org.arinfo.easystation.features.gestionClient.respository;

import org.arinfo.easystation.features.gestionClient.entities.Devis;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchDevisFactureRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface DevisRepo extends JpaRepository<Devis,Long> {


    @Query("select d from Devis d " +
            "where 1=1 " +
            "AND ( :#{#criteria.date} is null or d.date=:#{#criteria.date} ) " +
            "AND ( :#{#criteria.montant} is null or d.totalApayer=:#{#criteria.montant} ) " +
            "AND ( :#{#criteria.client} is null or d.client.nomComplet LIKE :#{#criteria.client} ) ")
    Page<Devis> search(Pageable pageable,@Param("criteria") SearchDevisFactureRequest request);
}
