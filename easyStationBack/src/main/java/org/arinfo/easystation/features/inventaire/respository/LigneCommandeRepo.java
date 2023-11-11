package org.arinfo.easystation.features.inventaire.respository;

import org.arinfo.easystation.features.inventaire.entities.LigneCommande;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LigneCommandeRepo extends JpaRepository<LigneCommande,Long> {

    Page<LigneCommande> findAllByCommande_CommandeId(Long commandeId, Pageable pageable);
}
