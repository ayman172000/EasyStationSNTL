package org.arinfo.easystation.features.pdf_generator.web;

import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.gestionClient.dto.DevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.FactureDTO;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.pdf_generator.dto.request.GenerateSituationAccountReq;
import org.arinfo.easystation.features.pdf_generator.services.PdfGeneratorService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class PdfGenerator {
    PdfGeneratorService service;

    @PostMapping("/generate/facture")
    public ResponseEntity<byte[]> generateInvoice(@RequestBody FactureDTO facture) throws Exception {
        try {
            // Utilisez invoiceData pour passer les données de la facture au service
            byte[] pdfBytes = service.generateFacture(facture);

            // Vous pouvez également spécifier le type de contenu dans les en-têtes de réponse
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentLength(pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/generate/operation-service")
    public ResponseEntity<byte[]> generateOperationService(@RequestBody OperationService operationService) throws Exception {
        try {
            // Utilisez invoiceData pour passer les données de la facture au service
            byte[] pdfBytes = service.generateOperationService(operationService);

            // Vous pouvez également spécifier le type de contenu dans les en-têtes de réponse
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentLength(pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/generate/devis")
    public ResponseEntity<byte[]> generateDevis(@RequestBody DevisDTO devisDTO) throws Exception {
        try {
            // Utilisez invoiceData pour passer les données de la facture au service
            byte[] pdfBytes = service.generateDevis(devisDTO);

            // Vous pouvez également spécifier le type de contenu dans les en-têtes de réponse
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentLength(pdfBytes.length);
            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/generate/Situation-compte")
    public ResponseEntity<byte[]> generateStuationCustomer(@RequestBody GenerateSituationAccountReq req) throws Exception {
        try {
            // Utilisez invoiceData pour passer les données de la facture au service
            byte[] pdfBytes = service.generateSituationCompte(req.getCompteId(),req.getFrom(),req.getTo());

            // Vous pouvez également spécifier le type de contenu dans les en-têtes de réponse
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentLength(pdfBytes.length);
            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/generate/Situation-compte-fournisseur")
    public ResponseEntity<byte[]> generateStuationFournisseur(@RequestBody GenerateSituationAccountReq req) throws Exception {
        try {
            // Utilisez invoiceData pour passer les données de la facture au service
            byte[] pdfBytes = service.generateSituationCompteFournisseur(req.getCompteId(),req.getFrom(),req.getTo());

            // Vous pouvez également spécifier le type de contenu dans les en-têtes de réponse
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentLength(pdfBytes.length);
            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }





}


