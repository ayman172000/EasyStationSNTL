package org.arinfo.easystation.features.gestionClient.respository;



import org.arinfo.easystation.features.gestionClient.dto.request.SearchVoitureRequest;
import org.arinfo.easystation.features.gestionClient.entities.Voiture;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VoitureRepo extends JpaRepository<Voiture,Long> {
    Page<Voiture> findAllByClient_ClientId(long clientId,Pageable pageable);

    @Query("select v from Voiture v where 1=1 " +
            "AND ( :#{#criteria.carburant} is null or v.carburant like :#{#criteria.carburant} ) " +
            "AND ( :#{#criteria.contourKilometrage} is null or v.contourKilometrage=:#{#criteria.contourKilometrage} ) " +
            "AND ( :#{#criteria.matricule} is null or v.matricule like :#{#criteria.matricule} ) " +
            "AND ( :#{#criteria.model} is null or v.model like :#{#criteria.model} ) " +
            "AND ( :#{#criteria.numeroChassis} is null or v.numeroChassis like :#{#criteria.numeroChassis} ) ")
    Page<Voiture> search(@Param("criteria") SearchVoitureRequest request, Pageable pageable);
}
