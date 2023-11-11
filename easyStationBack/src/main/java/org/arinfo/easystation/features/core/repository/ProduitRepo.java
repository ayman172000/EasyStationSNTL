package org.arinfo.easystation.features.core.repository;


import org.arinfo.easystation.features.core.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProduitRepo extends JpaRepository<Product,Long> {
    @Query("select p from Product  p " +
            "inner join Stock s on s.product.idProduit=p.idProduit " +
            "where s.quantite <=:qte")
    List<Product> productInRepture(@Param("qte") Long qte);

    @Query("select P from Product P where P.idProduit not in (select c.idProduit from Carburant c)" +
            "order by P.nom")
    List<Product> produitForOperationService();

    @Query("select  p from Product p where p.idProduit in " +
            "(select l.idProduit from LavageService l)")
    List<Product> produitForService();


    @Query("select p from Product p " +
            "join Stock s on s.product.idProduit=p.idProduit " +
            "where s.depot.depotId=:d and s.quantite>=:qte")
    List<Product> produitsByDepot(@Param("d") long depotId,@Param("qte") Long qte);



}
