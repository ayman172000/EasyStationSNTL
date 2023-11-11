package org.arinfo.easystation.features.gestionServiceAuto.respository;



import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.gestionServiceAuto.entities.VenteHuilePompiste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VenteHuilePompisteRepo extends JpaRepository<VenteHuilePompiste,Long> {

    List<VenteHuilePompiste> getAllByIndexer(boolean flag);

    @Query("select sum (v.product.prix*v.quantite) from VenteHuilePompiste v where v.employee.id=:id and v.indexer=false")
    double sommeVenteHuileByPomoiste(@Param("id") Long employeId);

    @Query("select sum (v.product.prix*v.quantite) " +
            "from VenteHuilePompiste v " +
            "where v.employee.id=:id and v.indexer=false and v.typePaiement='ESPECES'")
    double sommeVenteHuileByPomoisteEspece(@Param("id") Long employeId);

    @Query("select sum (v.product.prix*v.quantite) " +
            "from VenteHuilePompiste v " +
            "where v.employee.id=:id and v.indexer=false and v.typePaiement=:t")
    double sommeVenteHuileByPomoisteandTypePaiment(@Param("id") Long employeId, @Param("t") TypePaiement typePaiement);

}
