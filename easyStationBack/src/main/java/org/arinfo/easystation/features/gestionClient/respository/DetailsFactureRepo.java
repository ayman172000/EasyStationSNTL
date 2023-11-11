package org.arinfo.easystation.features.gestionClient.respository;



import org.arinfo.easystation.features.gestionClient.entities.DetailsFacture;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;

public interface DetailsFactureRepo extends JpaRepository<DetailsFacture,Long> {

    @Query("select df from DetailsFacture  df where df.facture.factureId=:id")
    List<DetailsFacture> getDetailsFacture(@Param("id") Long id);

    @Query("select df from DetailsFacture  df where df.facture.operationService.OperationServiceId=:id")
    List<DetailsFacture> getDetailsFactureByOperation(@Param("id") Long id);
}
