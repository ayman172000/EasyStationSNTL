package org.arinfo.easystation.features.inventaire.respository;

import org.arinfo.easystation.features.inventaire.entities.Depot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepotRepo extends JpaRepository<Depot,Long> {
    @Query("select d from Depot  d inner join Stock s on s.depot.depotId=d.depotId and s.product.idProduit =:id ")
    List<Depot> findByProduct(@Param("id") Long productId);
}
