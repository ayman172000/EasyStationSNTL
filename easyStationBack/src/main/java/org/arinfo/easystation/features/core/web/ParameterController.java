package org.arinfo.easystation.features.core.web;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.exception.CoreException;
import org.arinfo.easystation.features.core.service.CoreService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("easy-station/parametre")
@CrossOrigin("*")
public class ParameterController {

    private final CoreService service;
    @GetMapping("const")
    ApplicationConst getConst() throws CoreException {
        return service.getApplicationConst();
    }

    @PostMapping("const/{id}")
    ApplicationConst saveConst(@PathVariable(name = "id") Long id,
            @RequestBody ApplicationConst applicationConst) throws CoreException {
        if(id!=null)
            applicationConst.setId(id);
        return service.saveApplicationConst(applicationConst);
    }
}
