package org.arinfo.easystation.features.gestionCarburant.repository;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchVenteDirectRequest;
import org.arinfo.easystation.features.gestionCarburant.entities.VenteCarburantDirect;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VenteCarburantDirectRepo extends JpaRepository<VenteCarburantDirect,Long> {

    List<VenteCarburantDirect> findAllByIndexer(boolean flag);

    @Query("select v from VenteCarburantDirect v " +
            "where 1=1 " +
            "AND ( :#{#criteria.date} is null or v.date=:#{#criteria.date} ) " +
            "AND ( :#{#criteria.client} is null or v.client.nomComplet LIKE :#{#criteria.client} ) " +
            "AND ( :#{#criteria.montant} is null or v.montant=:#{#criteria.montant} ) " +
            "AND ( :#{#criteria.commande} is null or v.commande.commandeId = :#{#criteria.commande} ) ")
    Page<VenteCarburantDirect> search(Pageable pageable,@Param("criteria") SearchVenteDirectRequest request);
}
