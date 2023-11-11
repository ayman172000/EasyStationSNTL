package org.arinfo.easystation.features.gestionClient.respository;



import org.arinfo.easystation.features.analytics.dto.response.PaiementTypeAnalytics;
import org.arinfo.easystation.features.gestionClient.entities.OperationCompte;
import org.arinfo.easystation.features.gestionClient.enums.OriginOperation;
import org.arinfo.easystation.features.gestionClient.enums.TypePaiement;
import org.arinfo.easystation.features.ventes.enums.FromOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface OperationCompteRepo extends JpaRepository<OperationCompte,Long> {
    List<OperationCompte> findAllByCompte_CompteId(Long compteId);

    List<OperationCompte> findAllByDateOperation(Date date);

    @Query("select oc from OperationCompte oc where oc.indexer=:flag")
    List<OperationCompte> findAllByIndexer(boolean flag);


    List<OperationCompte> findAllBytypeOperation(String type);

    @Query("SELECT o FROM OperationCompte o " +
            "INNER JOIN Compte c on c.compteId = o.compte.compteId " +
            "INNER join Client cl on cl.clientId=c.client.clientId " +
            "WHERE  cl.clientId =:id and o.ficheVenteJour.ficheId=:fid and o.typeOperation=:type")
    List<OperationCompte> getAllByClient(@Param("id") Long clientId,
                                         @Param("fid")String id,
                                         @Param("type") String type);

    //@Query("select op from OperationCompte op where op.indexer=:ind AND op.fromWhat=:from")
    List<OperationCompte> findAllByFromWhatAndIndexer(FromOperation from, Boolean indexer);

    void deleteAllByIndexer(Boolean indexer);


    @Query("select oc from OperationCompte oc " +
            "where oc.dateOperation between  :d1 and :d2 and oc.compte.compteId=:id")
    List<OperationCompte> getEtatClientByIntervale(@Param("d1") Date d1
            ,@Param("d2") Date d2
            ,@Param("id")long compteId);

    @Query("select sum (o.montant) " +
            "from OperationCompte o " +
            "where o.employee.id=:id and o.typePaiement='ESPECE' and o.indexer=false and o.fromWhat='From_Carburant'")
    double sommeVenteEspeceEmployeCarburant(@Param("id") Long employeId);

    @Query("select sum (o.montant) from OperationCompte o " +
            "where o.employee.id=:id and o.indexer=false and o.typePaiement=:t and o.typeOperation='DEBIT'")
    double sommeVenteEspeceEmployeCarburantByTypePaiment(@Param("id") Long employeId, @Param("t") TypePaiement typePaiement);

    @Query("select new org.arinfo.easystation.features.analytics.dto.response.PaiementTypeAnalytics(oc.typePaiement,sum(oc.montant)) from OperationCompte oc " +
            "where oc.fromWhat=:fw and (oc.dateOperation <=:to and oc.dateOperation>=:from) " +
            "group by oc.typePaiement order by sum(oc.montant)")
    List<PaiementTypeAnalytics> getPaiementTypeAnalytics(FromOperation fw, Date from, Date to);
}


