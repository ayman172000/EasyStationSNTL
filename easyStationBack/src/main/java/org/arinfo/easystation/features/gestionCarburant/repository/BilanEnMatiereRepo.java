package org.arinfo.easystation.features.gestionCarburant.repository;



import org.arinfo.easystation.features.gestionCarburant.entities.BilanEnMatiere;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BilanEnMatiereRepo extends JpaRepository<BilanEnMatiere,Long> {

    List<BilanEnMatiere> findAllByIndexer(boolean flag);
}
