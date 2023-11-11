package org.arinfo.easystation.features.gestionClient.respository;



import org.arinfo.easystation.features.gestionCarburant.dto.request.SearchClientRequest;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ClientRepo extends JpaRepository<Client,Long> {
    @Query("select c from Client c where 1=1 " +
            "AND ( :#{#criteria.addresseMail} is null or c.addresseMail like :#{#criteria.addresseMail} ) " +
            "AND ( :#{#criteria.ice} is null or c.ice like :#{#criteria.ice} ) " +
            "AND ( :#{#criteria.nomComplet} is null or c.nomComplet like :#{#criteria.nomComplet} ) " +
            "AND ( :#{#criteria.raisonSocial} is null or c.raisonSocial= :#{#criteria.raisonSocial} ) " +
            "AND ( :#{#criteria.representantSte} is null or c.representantSte like :#{#criteria.representantSte} ) " +
            "AND ( :#{#criteria.telrepresentant} is null or c.telrepresentant like :#{#criteria.telrepresentant} ) ")
    Page<Client> search(@Param("criteria") SearchClientRequest request, Pageable pageable);
}
