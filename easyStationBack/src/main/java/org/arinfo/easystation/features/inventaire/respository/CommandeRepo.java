package org.arinfo.easystation.features.inventaire.respository;

import org.arinfo.easystation.features.analytics.dto.response.CommandeByType;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchVenteDirectRequest;
import org.arinfo.easystation.features.gestionClient.dto.request.SearchVoitureRequest;
import org.arinfo.easystation.features.inventaire.dto.request.SearchCommandeRequest;
import org.arinfo.easystation.features.inventaire.entities.Commande;
import org.arinfo.easystation.features.inventaire.enums.EtatCommande;
import org.arinfo.easystation.features.inventaire.enums.TypeCommande;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface CommandeRepo extends JpaRepository<Commande,Long> {

    List<Commande> findAllByTypeCommande(TypeCommande typeCommande);

    Page<Commande> findAllByFournisseur_FournisseurId(Long fournisseurId, Pageable pageable);

    @Query("select c from Commande c where 1=1 " +
            "AND ( :#{#criteria.dateCommande} is null or c.dateCommande=:#{#criteria.dateCommande} ) " +
            "AND ( :#{#criteria.etatCommande} is null or c.etatCommande=:#{#criteria.etatCommande} ) " +
            "AND ( :#{#criteria.typeCommande} is null or c.typeCommande=:#{#criteria.typeCommande} ) " +
            "AND ( :#{#criteria.fournisseur} is null or c.fournisseur.nomComplet like :#{#criteria.fournisseur} ) " +
            "AND ( :#{#criteria.fourniseurId} is null or c.fournisseur.fournisseurId=:#{#criteria.fourniseurId} ) ")
    Page<Commande> search(@Param("criteria") SearchCommandeRequest request, Pageable pageable);

    @Query("select count(c.commandeId) from Commande c where c.etatCommande=:etat")
    Long getCommandeEnCoursCount(@Param("etat") EtatCommande enCours);

    @Query("select new org.arinfo.easystation.features.analytics.dto.response.CommandeByType(c.typeCommande,count(c.commandeId))  from Commande c " +
            "where c.dateCommande>=:from and c.dateCommande<=:to " +
            "group by c.typeCommande")
    List<CommandeByType> getCommandeByTypeCount(Date from, Date to);
}
