package org.arinfo.easystation.features.gestionCarburant.repository;




import org.arinfo.easystation.features.analytics.dto.response.SortiePompeByPompe;
import org.arinfo.easystation.features.analytics.dto.response.VenteCarburantAnalytics;
import org.arinfo.easystation.features.analytics.dto.response.VenteCarburantByCarburantType;
import org.arinfo.easystation.features.analytics.dto.response.VenteCarburantByPompe;
import org.arinfo.easystation.features.gestionCarburant.dto.request.SortiePompeSearchRequest;
import org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee;
import org.arinfo.easystation.features.gestionCarburant.entities.SortiePompe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.Date;
import java.util.List;
import java.util.Objects;


public interface SortiePompeRepo extends JpaRepository<SortiePompe, Long> {

    @Query("select s from SortiePompe  s where s.date = :d or s.pompistes.id=:id")
    List<SortiePompe> searchSortiePompeByDateAndPompiste(@Param("id") Long pompisteId,@Param("d") Date date);

    List<SortiePompe> getSortiePompeByPompistes_Id(Long pompisteId);


    @Query("select s from SortiePompe  s where s.date=:d and s.pompistes.id=:i")
    List<SortiePompe> getSortiePompeByDate(@Param("d") Date date,@Param("i") Long id);


    List<SortiePompe> findAllByDate(Date date);


    List<SortiePompe> findAllByIndexer(boolean flag);

    void deleteAllByIndexer(Boolean indexer);

    @Query("select sum (s.totalVendueEnDh) from SortiePompe  s")
    double getTotalVente();

    @Query("select sum (s.totalVendueEnDh) from SortiePompe  s where s.pompistes.id=:id and s.indexer=false")
    double getSommeVenteByPompiste(@Param("id") Long pompisteId);


    @Query("SELECT new org.arinfo.easystation.features.analytics.dto.response.VenteCarburantAnalytics(s.pompe.reservoir.carburant.nom, s.pompistes.nom, s.pompistes.prenom, SUM(s.totalVendueEnLitre), SUM(s.totalVendueEnDh)) " +
            "FROM SortiePompe s " +
            "WHERE s.date BETWEEN :from AND :to " +
            "GROUP BY s.pompe.reservoir.carburant.nom, s.pompistes.nom, s.pompistes.prenom,s.totalVendueEnLitre, s.totalVendueEnDh " +
            "ORDER BY SUM(s.totalVendueEnDh)")
    List<VenteCarburantAnalytics> getVenteAnalytics(@Param("from") Date from, @Param("to") Date to);


    @Query("select new org.arinfo.easystation.features.analytics.dto.response.VenteCarburantByPompe(" +
            "s.pompe.nom ," +
            "sum(s.totalVendueEnLitre)) " +
            "from SortiePompe s " +
            "join Pompe p on p.pompeId=s.pompe.pompeId " +
            "where s.date<=:to and s.date>=:from " +
            "group by p.nom order by sum(s.totalVendueEnLitre)")
    List<VenteCarburantByPompe> getVenteCarburantByPompe(Date from, Date to);


    @Query("select sp from SortiePompe sp " +
            "WHERE 1=1 " +
            "AND ( :#{#criteria.date} is null or sp.date=:#{#criteria.date} ) " +
            "AND ( :#{#criteria.lastIndex} is null or sp.lastIndex=:#{#criteria.lastIndex} ) " +
            "AND ( :#{#criteria.curentIndex} is null or sp.curentIndex=:#{#criteria.curentIndex} ) " +
            "AND ( :#{#criteria.carburant} is null or sp.pompe.reservoir.carburant.nom LIKE :#{#criteria.carburant} ) " +
            "AND ( :#{#criteria.pompe} is null or sp.pompe.nom like :#{#criteria.pompe} ) " +
            "AND ( :#{#criteria.pompistes} is null or sp.pompistes.nom LIKE :#{#criteria.pompistes} ) " +
            "AND ( :#{#criteria.totalVendueEnDh} is null or sp.totalVendueEnDh=:#{#criteria.totalVendueEnDh} ) " +
            "AND ( :#{#criteria.totalVendueEnLitre} is null or sp.totalVendueEnLitre=:#{#criteria.totalVendueEnLitre} ) ")
    Page<SortiePompe> search(@Param("criteria") SortiePompeSearchRequest request,Pageable pageable);

    @Query("select new org.arinfo.easystation.features.gestionCarburant.dto.response.VenteByEmployee(s.pompistes.nom,s.pompistes.prenom,sum(s.totalVendueEnDh)) from SortiePompe s " +
            "join Pompiste p on p.id=s.pompistes.id " +
            "where s.date>=:from and s.date<=:to " +
            "group by s.pompistes.nom,s.pompistes.prenom order by sum(s.totalVendueEnDh)")
    List<VenteByEmployee> getVenteByPompiste(Date from,Date to);

    @Query("select new org.arinfo.easystation.features.analytics.dto.response.VenteCarburantByCarburantType(sp.pompe.reservoir.carburant.typeCarburant,sum(sp.totalVendueEnLitre)) from SortiePompe sp " +
            "where sp.date>=:from and sp.date<=:to " +
            "group by sp.pompe.reservoir.carburant.typeCarburant order by sum(sp.totalVendueEnLitre)")
    List<VenteCarburantByCarburantType> getVenteCarburantAnalyticsByType(Date from, Date to);

    @Query("select new org.arinfo.easystation.features.analytics.dto.response.SortiePompeByPompe(p.nom,sum(s.totalVendueEnLitre)) from SortiePompe s " +
            "join Pompe p on p.pompeId=s.pompe.pompeId " +
            "where s.date>=:from and s.date<=:to " +
            "group by p.nom order by sum(s.totalVendueEnLitre)")
    List<SortiePompeByPompe> getSortiePompeByPompeAnalytics(Date from, Date to);
}


