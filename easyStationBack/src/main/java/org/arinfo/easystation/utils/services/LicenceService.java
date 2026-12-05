package org.arinfo.easystation.utils.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;

@Configuration
@Slf4j
public class LicenceService {
    @Autowired
    private ConfigurableApplicationContext context;
    @Scheduled(cron = "0 0 0 * * ?")
    public void scheduleShutdown() {
        log.info("Scheduled start!!!!");
        LocalDate givenDate = LocalDate.of(2023, 12, 31);
        LocalDate currentDate = LocalDate.now();
        if(!currentDate.isBefore(givenDate))
        {
            log.info("verifier votre license ou contacter votre fournisseur");
            log.info("pour plus d'information contactez-nous sur:");
            log.info("+212661562509");
            log.info("Arrêt forcé de l'application...");
//            context.close();
        }
        log.info("Scheduled end!!!!");
    }
}
