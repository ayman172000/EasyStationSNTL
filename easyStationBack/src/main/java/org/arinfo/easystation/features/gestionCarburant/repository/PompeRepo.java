package org.arinfo.easystation.features.gestionCarburant.repository;



import org.arinfo.easystation.features.gestionCarburant.dto.request.pompeRequest.SearchPompeDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.Pompe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PompeRepo extends JpaRepository<Pompe,Long> {
    @Query("select p from Pompe p where p.pompeId not in " +
            "(select s.pompe.pompeId from SortiePompe s " +
            "where s.indexer=:flag)")
    List<Pompe> getAllPompeByIndexer(@Param("flag") boolean flag);
    @Transactional(readOnly = true,propagation = Propagation.SUPPORTS)
    @Query("select p from Pompe p \n" +
            "where 1 = 1 " +
            "AND ( :#{#criteria.carburant} is null or p.reservoir.carburant.typeCarburant = :#{#criteria.carburant} ) "+
            "AND ( :#{#criteria.nom} is null or p.nom like :#{#criteria.nom} ) "+
            "AND ( :#{#criteria.reservoir} is null or p.reservoir.nom like :#{#criteria.reservoir} ) "+
            "AND ( :#{#criteria.indice} is null or p.indiceElectronique = :#{#criteria.indice} ) "+
            "AND ( :#{#criteria.melange} is null or p.melange = :#{#criteria.melange} ) "
    )
    Page<Pompe> searchPompes(@Param("criteria") SearchPompeDTO searchPompeDTO,
                             Pageable pageable);
}
