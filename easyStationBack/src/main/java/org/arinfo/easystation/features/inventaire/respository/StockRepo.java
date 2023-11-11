package org.arinfo.easystation.features.inventaire.respository;

import org.arinfo.easystation.features.inventaire.entities.Stock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StockRepo extends JpaRepository<Stock,Long> {

    @Query("select s from Stock s where s.depot.depotId=:d and s.product.idProduit=:p")
    List<Stock> findAllByDepot_DepotIdAndProduct_IdProduit(@Param("d") Long depotId, @Param("p") Long productId);

    List<Stock> findAllByDepot_DepotId(Long depotId);

    @Query("select s from Stock s where s.depot.depotId=:d")
    Page<Stock> findAllByProductDepot(@Param("d") Long id
            ,Pageable pageable);


    @Query("select s from Stock s  where s.product.idProduit=:id")
    List<Stock> stockByProduit(@Param("id") Long idPoroduit);


    @Query("select s from Stock s where s.depot.depotId=:d and s.quantite>=1")
    List<Stock> findAllByProductDepotQte(@Param("d") Long Id);

    @Query("select s from Stock s where  s.quantite<=:q")
    List<Stock> findAllByProductInrepture(@Param("q") Long qte);


}
