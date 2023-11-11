package org.arinfo.easystation.features.inventaire.respository;

import org.arinfo.easystation.features.inventaire.entities.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FournisseurRepo extends JpaRepository<Fournisseur,Long> {

    
}
