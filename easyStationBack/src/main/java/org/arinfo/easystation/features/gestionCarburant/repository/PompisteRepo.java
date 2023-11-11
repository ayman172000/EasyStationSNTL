package org.arinfo.easystation.features.gestionCarburant.repository;



import org.arinfo.easystation.features.gestionCarburant.entities.Pompe;
import org.arinfo.easystation.features.gestionCarburant.entities.Pompiste;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PompisteRepo extends JpaRepository<Pompiste,Long> {

}
