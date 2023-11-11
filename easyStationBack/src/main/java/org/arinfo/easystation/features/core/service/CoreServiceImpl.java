package org.arinfo.easystation.features.core.service;

import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.exception.CoreException;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@AllArgsConstructor
@Service
@Transactional
public class CoreServiceImpl extends CoreService {
    ApplicationRepo applicationRepo;
    @Override
    public ApplicationConst getApplicationConst() throws CoreException {
        Optional<ApplicationConst> constOptional = applicationRepo.findById(1L);
        if(constOptional.isPresent())
            return applicationRepo.findById(1L).get();
        throw new CoreException("Merci d'initialiser l'application");
    }

    @Override
    public ApplicationConst saveApplicationConst(ApplicationConst applicationConst) {
        return applicationRepo.save(applicationConst);
    }
}
