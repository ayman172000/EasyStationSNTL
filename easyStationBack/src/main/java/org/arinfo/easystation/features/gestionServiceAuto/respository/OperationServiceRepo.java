package org.arinfo.easystation.features.gestionServiceAuto.respository;

import org.arinfo.easystation.features.analytics.dto.response.VenteServiceAnalytics;
import org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee;
import org.arinfo.easystation.features.gestionServiceAuto.dto.request.SearchOperationServiceRequest;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface OperationServiceRepo extends JpaRepository<OperationService,Long> {

    List<OperationService> findAllByDate(Date date);

    List<OperationService> findAllByIndexer(boolean flag);

    Page<OperationService> findAllByVoitureVoitureId(long voitureId, Pageable pageable);

    @Query("select new org.arinfo.easystation.features.analytics.dto.response.VenteServiceAnalytics( " +
            "sum(o.totalApayer)," +
            "op.nom,op.prenom) " +
            "from OperationService o " +
            "join Operateur op on o.operateur.id=op.id " +
            "where o.etatOperation='REGLER' and (o.date<=:to and o.date>=:from)" +
            "group by op.nom ,op.prenom " +
            "order by sum(o.totalApayer)")
    List<VenteServiceAnalytics> getVenteServiceAnalytics(Date from, Date to);


    @Query("select os from OperationService  os where 1=1 " +
            "AND ( :#{#criteria.date} is null or os.date=:#{#criteria.date} ) " +
            "AND ( :#{#criteria.client} is null or os.client.nomComplet like :#{#criteria.client} ) " +
            "AND ( :#{#criteria.operateur} is null or os.operateur.nom like :#{#criteria.operateur} ) " +
            "AND ( :#{#criteria.voiture} is null or os.voiture.matricule like :#{#criteria.voiture} ) " +
            "AND ( :#{#criteria.status} is null or os.etatOperation = :#{#criteria.status} ) ")
    Page<OperationService> search(Pageable pageable,@Param("criteria") SearchOperationServiceRequest request);

    @Query("select new org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee(p.nom,p.prenom,sum(s.totalApayer)) from OperationService s " +
            "join Operateur p on s.operateur.id=p.id " +
            "where s.date>=:from and s.date<=:to " +
            "group by p.nom,p.prenom order by sum(s.totalApayer)")
    List<VenteByEmployee> getVenteByOperateur(Date from, Date to);
}


