package org.arinfo.easystation.features.gestionCarburant.repository;


import org.arinfo.easystation.features.analytics.dto.response.CarburantReptureResponse;
import org.arinfo.easystation.features.gestionCarburant.entities.Reservoir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservoirRepo extends JpaRepository<Reservoir,Long> {

    List<Reservoir> findAllByCarburant_IdProduit(Long carburantId);
    @Query("select r from Reservoir r where r.carburant.idProduit=:carburantId")
    List<Reservoir> getAllreservoirByCarburant(@Param("carburantId") Long carburantId);

    @Query("select new org.arinfo.easystation.features.analytics.dto.response.CarburantReptureResponse(r.nom,r.carburant.nom,r.quantiteTheorique) " +
            "from Reservoir r " +
            "where r.quantiteTheorique<=(r.capacite*(25/100))")
    List<CarburantReptureResponse> getCarburantEnRepture();
}
