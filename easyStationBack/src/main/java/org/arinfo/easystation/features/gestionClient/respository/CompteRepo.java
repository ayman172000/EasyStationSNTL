package org.arinfo.easystation.features.gestionClient.respository;



import org.arinfo.easystation.features.analytics.dto.response.CompteClientPlafon;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompteRepo extends JpaRepository<Compte,Long> {



    @Query("select c from Compte  c where c.client.clientId=:id")
    List<Compte> findAllByClient_ClientId(@Param("id") Long clientId);
    List<Compte> findAll();


    @Query("select c.client from Compte c where c.compteId=:id")
    Client getClientByCompteId(@Param("id") long id);

    @Query("select  new org.arinfo.easystation.features.analytics.dto.response.CompteClientPlafon(c.client.nomComplet,c.plafon,c.credit,c.debit) " +
            "from Compte c " +
            "join Client cl on cl.clientId=c.client.clientId " +
            "where ABS(c.credit-c.debit) >= (c.plafon-((c.plafon*25)/100))")
    List<CompteClientPlafon> getPlafonAnalytics();

    @Query("select sum((c.credit-c.debit)) from Compte c where (c.credit-c.debit)>0")
    Double getSumClientCriditeur();

    @Query("select sum((c.credit-c.debit)) from Compte c where (c.credit-c.debit)<0")
    Double getSumClientDebiteur();

}
