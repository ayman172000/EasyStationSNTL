package org.arinfo.easystation.features.core.repository;



import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.entities.Vignette;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface VignetteRepo extends JpaRepository<Vignette,Long> {
    @Query("SELECT v FROM Vignette v  WHERE v.factured = false AND v.avecTimber = true order by v.id asc ")
    List<Vignette> getAllNotFactured();

    @Query("SELECT v FROM Vignette v order by v.id")
    List<Vignette> getAll();

    @Query("SELECT v FROM Vignette v where v.NULERO_BON=:numB")
    Optional<Vignette> findByNULERO_BON(@Param("numB") String numeroBon);
}
