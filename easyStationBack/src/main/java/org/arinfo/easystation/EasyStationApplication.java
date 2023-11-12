package org.arinfo.easystation;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.gestionClient.entities.Client;
import org.arinfo.easystation.features.gestionClient.entities.Compte;
import org.arinfo.easystation.features.gestionClient.entities.Voiture;
import org.arinfo.easystation.features.gestionClient.enums.CategorieVoiture;
import org.arinfo.easystation.features.gestionClient.enums.RaisonSociale;
import org.arinfo.easystation.features.gestionClient.respository.ClientRepo;
import org.arinfo.easystation.features.gestionClient.respository.CompteRepo;
import org.arinfo.easystation.features.gestionClient.respository.VoitureRepo;
import org.arinfo.easystation.features.pdf_generator.services.ExcelGenrator;
import org.arinfo.easystation.security.dao.AppUserRepository;
import org.arinfo.easystation.security.entities.AppRole;
import org.arinfo.easystation.security.entities.AppUser;
import org.arinfo.easystation.security.service.AccountService;
import org.arinfo.easystation.utils.services.ConverterChiffreToLettre;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.time.LocalDate;

@SpringBootApplication
@OpenAPIDefinition
@EnableScheduling
@RefreshScope
public class EasyStationApplication extends SpringBootServletInitializer {
    private final AppUserRepository appUserRepository;

    public EasyStationApplication(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Value("${databaseUser}")
    String user;
    public static void main(String[] args) {
        LocalDate givenDate = LocalDate.of(2023, 12, 31);
        LocalDate currentDate = LocalDate.now();
        if(currentDate.isBefore(givenDate))
        {
            SpringApplication.run(EasyStationApplication.class, args);
        }
        else
        {
            System.out.println("verifier votre license ou contacter votre fournisseur");
            System.out.println("pour plus d'information contactez-nous sur:");
            System.out.println("+212661562509");
        }
    }


    @Bean
    public CommandLineRunner lineRunner(final ApplicationRepo  applicationRepo,
                                        final ClientRepo clientRepo,
                                        final CompteRepo compteRepo,
                                        final VoitureRepo voitureRepo,
                                        final ConverterChiffreToLettre converterChiffreToLettre,
                                        final AppUserRepository userRepository,
                                        final AccountService accountService,
                                        final ExcelGenrator excelGenrator)
    {
        return args -> {
            if(!applicationRepo.findById(1L).isPresent())
            {
                /*AppRole role=new AppRole();
                role.setRoleName("ADMIN");
                AppRole adminRole = roleRepository.save(role);
                role.setRoleName("SERVICE_MANAGER");
                AppRole serviceRole = roleRepository.save(role);
                role.setRoleName("CARBURANT_MANAGER");
                AppRole carburantRole = roleRepository.save(role);
                AppUser user=new AppUser();
                user.setActived(true);
                user.setPassword("admin");
                user.setUsername("admin");
                user.setRoles(Arrays.asList(adminRole,serviceRole,carburantRole));
                userRepository.save(user);*/
                Compte compte = compteRepo.save(Compte.builder()
                        .compteId(1L)
                        .debit(0)
                        .credit(0)
                        .plafon(Integer.MAX_VALUE)
                        .build());
                Client save = clientRepo.save(Client.builder()
                        .addresse("address")
                        .addresseMail("mail@mail.com")
                        .identifiantFiscal("iff")
                        .raisonSocial(RaisonSociale.PERSONNE_PHYSIQUE)
                        .nomComplet("CLIENT_PASSAGER")
                        .ice("ice")
                        .RC("rc")
                        .telephone("tele")
                        .representantSte("CLIENT_PASSAGER")
                        .telrepresentant("tel")
                        .compte(compte)
                        .build());
                compte.setClient(save);
                compteRepo.save(compte);
                voitureRepo.save(Voiture.builder()
                                .carburant("CARBURANT")
                                .categorieVoiture(CategorieVoiture.BREAK)
                                .model("MODEL")
                                .marque("MARQUE")
                                .isHybride(true)
                                .matricule("MATRICULE")
                                .client(save)
                                .contourKilometrage(0)
                                .nombreCylindre(6)
                                .numeroChassis("CHASSIE")
                                .puissanceFiscale(4)
                        .build());
                ApplicationConst Const=new ApplicationConst();
                Const.setMelange((float) 0);
                Const.setPlafonRepture(0L);
                Const.setId(1L);
                applicationRepo.save(Const);
                AppRole adminRole = accountService.save(new AppRole(null, "ADMIN"));
                AppRole serviceRole = accountService.save(new AppRole(null, "SERVICE_MANAGER"));
                AppRole carburantRole = accountService.save(new AppRole(null, "CARBURANT_MANAGER"));
                AppUser user = accountService.saveUser("admin", "admin", "admin", adminRole.getId());
                accountService.addRoleToUser(user.getId(),serviceRole.getId());
                accountService.addRoleToUser(user.getId(),carburantRole.getId());
            }
        };
    }


    @Bean
    BCryptPasswordEncoder getBCPE(){
        return new BCryptPasswordEncoder();
    }
}
