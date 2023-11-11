package org.arinfo.easystation.features.core.repository;



import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.entities.Vignette;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface VignetteRepo extends JpaRepository<Vignette,Long> {
    @Query("SELECT v FROM Vignette v  WHERE v.factured = false AND v.avecTimber = true")
    List<Vignette> getAllNotFactured();

    @Query("SELECT v FROM Vignette v order by v.id")
    List<Vignette> getAll();
}
