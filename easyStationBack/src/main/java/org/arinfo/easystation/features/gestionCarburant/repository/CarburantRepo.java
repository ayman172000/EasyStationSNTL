package org.arinfo.easystation.features.gestionCarburant.repository;

import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.Carburant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CarburantRepo extends JpaRepository<Carburant,Long> {

    @Query("select c from Carburant c where 1=1 " +
            "AND ( :#{#criteria.nom} is null or c.nom like :#{#criteria.nom} ) " +
            "AND ( :#{#criteria.cout} is null or c.cout = :#{#criteria.cout} ) " +
            "AND ( :#{#criteria.prix} is null or c.prix = :#{#criteria.prix} ) " +
            "AND ( :#{#criteria.ref} is null or c.ref LIKE :#{#criteria.ref} ) " )
    Page<Carburant> serach(Pageable pageable,@Param("criteria") SearchCarburantDTO request);
}
