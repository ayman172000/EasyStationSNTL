package org.arinfo.easystation.features.core.repository;



import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ApplicationRepo extends JpaRepository<ApplicationConst,Long> {


    @Query("select ap.tauxTvaCarburant from ApplicationConst ap where ap.id=1")
    Optional<Double> getTauxTVACarburant();
    @Query("select ap.tauxTvaService from ApplicationConst ap where ap.id=1")
    Optional<Double> getTauxTVAService();
    @Query("select ap.melange from ApplicationConst ap where ap.id=1")
    Optional<Double> getAdditionMelange();
    @Query("select ap.plafonRepture from ApplicationConst ap where ap.id=1")
    Long getPlafonRepture();

    Optional<ApplicationConst> findById(Long id);
}
