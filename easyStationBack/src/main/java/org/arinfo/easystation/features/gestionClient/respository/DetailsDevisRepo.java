package org.arinfo.easystation.features.gestionClient.respository;

import org.arinfo.easystation.features.gestionClient.entities.DetailsDevis;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DetailsDevisRepo extends JpaRepository<DetailsDevis,Long> {
    @Query("select dtd from DetailsDevis dtd where dtd.devis.devisId=:i")
    List<DetailsDevis> getDetailsDevis(@Param("i")Long id);
}
