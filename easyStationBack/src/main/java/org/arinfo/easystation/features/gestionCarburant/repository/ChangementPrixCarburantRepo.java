package org.arinfo.easystation.features.gestionCarburant.repository;

import org.arinfo.easystation.features.gestionCarburant.entities.ChangementPrixCarburant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChangementPrixCarburantRepo extends JpaRepository<ChangementPrixCarburant,Long>{
}
