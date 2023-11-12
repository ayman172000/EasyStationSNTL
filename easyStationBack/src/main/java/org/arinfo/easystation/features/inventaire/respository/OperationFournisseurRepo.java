package org.arinfo.easystation.features.inventaire.respository;


import org.arinfo.easystation.features.inventaire.entities.OperationFournisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface OperationFournisseurRepo extends JpaRepository<OperationFournisseur,Long> {

   @Query("select op from OperationFournisseur op where op.fournisseurId=:id")
    List<OperationFournisseur> findAllByFournisseur_FournisseurId(Long id);

    @Query("select op from OperationFournisseur op where op.fournisseurId=:id and op.date>=:from AND op.date<=:to")
    List<OperationFournisseur> findAllByFournisseur_FournisseurId(Long id, Date from,Date to);
}
