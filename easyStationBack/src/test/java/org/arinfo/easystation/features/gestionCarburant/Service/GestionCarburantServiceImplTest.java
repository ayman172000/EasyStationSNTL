package org.arinfo.easystation.features.gestionCarburant.Service;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyDouble;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;

import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.core.repository.EmployeeRepo;
import org.arinfo.easystation.features.core.repository.ProduitRepo;
import org.arinfo.easystation.features.gestionCarburant.dto.request.carburantRequest.SearchCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.mapper.CarburantMapper;
import org.arinfo.easystation.features.gestionCarburant.repository.BilanEnMatiereRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.CarburantRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.ChangementPrixCarburantRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.PompeRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.ReservoirRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.SortiePompeRepo;
import org.arinfo.easystation.features.gestionCarburant.repository.VenteCarburantDirectRepo;
import org.arinfo.easystation.features.hr.services.HRService;
import org.arinfo.easystation.features.inventaire.respository.FournisseurRepo;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {GestionCarburantServiceImpl.class})
@ExtendWith(SpringExtension.class)
class GestionCarburantServiceImplTest {
    @MockBean
    private ApplicationRepo applicationRepo;

    @MockBean
    private BilanEnMatiereRepo bilanEnMatiereRepo;

    @MockBean
    private CarburantMapper carburantMapper;

    @MockBean
    private CarburantRepo carburantRepo;

    @MockBean
    private ChangementPrixCarburantRepo changementPrixCarburantRepo;

    @MockBean
    private EmployeeRepo employeeRepo;

    @MockBean
    private FournisseurRepo fournisseurRepo;

    @Autowired
    private GestionCarburantServiceImpl gestionCarburantServiceImpl;

    @MockBean
    private HRService hRService;

    @MockBean
    private PompeRepo pompeRepo;

    @MockBean
    private ProduitRepo produitRepo;

    @MockBean
    private ReservoirRepo reservoirRepo;

    @MockBean
    private SortiePompeRepo sortiePompeRepo;

    @MockBean
    private VenteCarburantDirectRepo venteCarburantDirectRepo;

    /**
     * Method under test: {@link GestionCarburantServiceImpl#getListCarburant(int, int, String, String, SearchCarburantDTO)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testGetListCarburant() {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.IllegalArgumentException: No enum constant org.springframework.data.domain.Sort.Direction.Sort Direction
        //       at java.lang.Enum.valueOf(Enum.java:238)
        //       at org.arinfo.easystation.features.gestionCarburant.Service.GestionCarburantServiceImpl.getListCarburant(GestionCarburantServiceImpl.java:186)
        //   See https://diff.blue/R013 to resolve this issue.

        SearchCarburantDTO searchCarburantDTO = new SearchCarburantDTO();
        searchCarburantDTO.setCout(10.0d);
        searchCarburantDTO.setNom("Nom");
        searchCarburantDTO.setPrix(10.0d);
        searchCarburantDTO.setRef("Ref");
        gestionCarburantServiceImpl.getListCarburant(1, 3, "Sort Direction", "Sort By", searchCarburantDTO);
    }

    /**
     * Method under test: {@link GestionCarburantServiceImpl#getListCarburant(int, int, String, String, SearchCarburantDTO)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testGetListCarburant2() {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.IllegalArgumentException: No enum constant org.springframework.data.domain.Sort.Direction.Sort Direction
        //       at java.lang.Enum.valueOf(Enum.java:238)
        //       at org.arinfo.easystation.features.gestionCarburant.Service.GestionCarburantServiceImpl.getListCarburant(GestionCarburantServiceImpl.java:186)
        //   See https://diff.blue/R013 to resolve this issue.

        SearchCarburantDTO searchCarburantDTO = mock(SearchCarburantDTO.class);
        doNothing().when(searchCarburantDTO).setCout(anyDouble());
        doNothing().when(searchCarburantDTO).setNom((String) any());
        doNothing().when(searchCarburantDTO).setPrix(anyDouble());
        doNothing().when(searchCarburantDTO).setRef((String) any());
        searchCarburantDTO.setCout(10.0d);
        searchCarburantDTO.setNom("Nom");
        searchCarburantDTO.setPrix(10.0d);
        searchCarburantDTO.setRef("Ref");
        gestionCarburantServiceImpl.getListCarburant(1, 3, "Sort Direction", "Sort By", searchCarburantDTO);
    }
}

