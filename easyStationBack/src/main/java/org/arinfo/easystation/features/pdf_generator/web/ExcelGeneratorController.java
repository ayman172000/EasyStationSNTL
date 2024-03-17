package org.arinfo.easystation.features.pdf_generator.web;

import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.core.dto.request.VignetteReq;
import org.arinfo.easystation.features.core.entities.Vignette;
import org.arinfo.easystation.features.pdf_generator.services.ExcelGenrator;
import org.arinfo.easystation.features.ventes.exceptions.VenteException;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class ExcelGeneratorController {
    ExcelGenrator excelGenrator;

    @PostMapping("/vignette")
    public Vignette saveVignette(@RequestBody VignetteReq req) throws Exception {
        return excelGenrator.saveVignette(req);
    }

    @PutMapping("/vignette/{id}")
    public Vignette updateVignette(@PathVariable(name = "id") Long id,@RequestBody VignetteReq req) throws Exception {
        return excelGenrator.updateVignette(req,id);
    }

    @GetMapping("/vignette/{id}")
    public Vignette getVignette(@PathVariable(name = "id") Long id) throws Exception {
        return excelGenrator.getVignetteById(id);
    }

    @DeleteMapping("/vignette/{id}")
    public void deleteVignette(@PathVariable(name = "id") Long id) throws Exception {
        excelGenrator.deleteVignette(id);
    }

    @PutMapping("/vignette/factured")
    public Vignette updateVignette(@RequestBody Vignette vignette) throws Exception {
        return excelGenrator.setFactured(vignette);
    }

    @GetMapping("/vignettes")
    public List<Vignette> getListVignettes()  {
        return excelGenrator.getListVignette();
    }



    @PostMapping("vignette/generate-file")
    public void generateFile(@RequestBody Long numeroFacture) throws IOException, VenteException {
        excelGenrator.invokeCreateFileSNTLInvoice(numeroFacture);
    }
}
