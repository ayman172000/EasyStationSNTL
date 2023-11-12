package org.arinfo.easystation.features.pdf_generator.services;


import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.gestionClient.dto.DevisDTO;
import org.arinfo.easystation.features.gestionClient.dto.FactureDTO;
import org.arinfo.easystation.features.gestionClient.dto.OperationCompteDTO;
import org.arinfo.easystation.features.gestionClient.entities.*;
import org.arinfo.easystation.features.gestionClient.respository.ClientRepo;
import org.arinfo.easystation.features.gestionClient.respository.DetailsDevisRepo;
import org.arinfo.easystation.features.gestionClient.respository.DetailsFactureRepo;
import org.arinfo.easystation.features.gestionClient.services.GestionClient;
import org.arinfo.easystation.features.gestionServiceAuto.entities.DetailsOperationService;
import org.arinfo.easystation.features.gestionServiceAuto.entities.OperationService;
import org.arinfo.easystation.features.gestionServiceAuto.respository.DetailsOperationServiceRepo;
import org.arinfo.easystation.features.inventaire.entities.Fournisseur;
import org.arinfo.easystation.features.inventaire.entities.OperationFournisseur;
import org.arinfo.easystation.features.inventaire.exceptions.InventaireException;
import org.arinfo.easystation.features.inventaire.respository.FournisseurRepo;
import org.arinfo.easystation.features.inventaire.respository.OperationFournisseurRepo;
import org.arinfo.easystation.utils.services.ConverterChiffreToLettre;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import java.io.ByteArrayOutputStream;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@AllArgsConstructor
public class PdfGeneratorService {
    ApplicationRepo applicationRepo;
    DetailsFactureRepo detailsFactureRepo;
    DetailsDevisRepo detailsDevisRepo;
    GestionClient gestionClient;
    ClientRepo clientRepo;
    ConverterChiffreToLettre converterChiffreToLettre;
    DetailsOperationServiceRepo detailsOperationServiceRepo;
    OperationFournisseurRepo operationFournisseurRepo;
    FournisseurRepo fournisseurRepo;
    private final TemplateEngine templateEngine;

    public byte[] generateFacture(FactureDTO facture) {
        try {
            ApplicationConst applicat = applicationRepo.findById(1L).get();
            List<DetailsFacture> detailsFacture = detailsFactureRepo.getDetailsFacture(facture.getFactureId());
            Map<String,Object> model=new HashMap<>();
            model.put("ice",applicat.getIce());
            model.put("rc",applicat.getRc());
            model.put("patente",applicat.getPatente());
            model.put("cnss",applicat.getCnss());
            model.put("idenIf",applicat.getIdentifinatFiscal());
            model.put("compte",applicat.getCompteBancaire());
            model.put("siege",applicat.getSiege());
            model.put("tele",applicat.getTelephone());
            model.put("fix",applicat.getFixe());
            model.put("companyName",applicat.getNom());
            model.put("companyAddress",applicat.getAddresse());
            model.put("companyPhone",applicat.getTelephone());
            model.put("companyEmail",applicat.getTelephone());
            model.put("clientName",facture.getClient().getNomComplet());
            model.put("clientAddress",facture.getClient().getAddresse());
            model.put("clientEmail",facture.getClient().getAddresseMail());
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String formattedDate = sdf.format(facture.getDate());
            model.put("invoiceDate",formattedDate);
            model.put("invoiceNumber",facture.getFactureId());
            model.put("totalHT",facture.getTotal() - (facture.getTotal() * facture.getTauxTVA()));
            model.put("tva",facture.getTauxTVA());
            model.put("totalTTC",facture.getTotal());
            model.put("totalText",facture.getTotalEnLettre());
            model.put("invoice",detailsFacture);
            Context context = new Context();
            context.setVariables(model);
            String html = templateEngine.process("factureTemplate", context);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);

            return outputStream.toByteArray();
        }catch (Exception e)
        {
            throw new RuntimeException(e.getMessage());
        }

    }
    public byte[] generateDevis(DevisDTO devis) {
        try {
            ApplicationConst applicat = applicationRepo.findById(1L).get();
            List<DetailsDevis> detailsDevis = detailsDevisRepo.getDetailsDevis(devis.getDevisId());
            Map<String,Object> model=new HashMap<>();
            model.put("ice",applicat.getIce());
            model.put("rc",applicat.getRc());
            model.put("patente",applicat.getPatente());
            model.put("cnss",applicat.getCnss());
            model.put("idenIf",applicat.getIdentifinatFiscal());
            model.put("compte",applicat.getCompteBancaire());
            model.put("siege",applicat.getSiege());
            model.put("tele",applicat.getTelephone());
            model.put("fix",applicat.getFixe());
            model.put("companyName",applicat.getNom());
            model.put("companyAddress",applicat.getAddresse());
            model.put("companyPhone",applicat.getTelephone());
            model.put("companyEmail",applicat.getTelephone());
            model.put("clientName",devis.getClient().getNomComplet());
            model.put("clientAddress",devis.getClient().getAddresse());
            model.put("clientEmail",devis.getClient().getAddresseMail());
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String formattedDate = sdf.format(devis.getDate());
            model.put("invoiceDate",formattedDate);
            model.put("invoiceNumber",devis.getDevisId());
            model.put("totalHT",devis.getTotalApayer());
            model.put("tva",0.25);
            model.put("totalTTC",devis.getTotalApayer());
            model.put("totalText",devis.getTotalApayerEnLettre());
            model.put("invoice",detailsDevis);
            Context context = new Context();
            context.setVariables(model);
            String html = templateEngine.process("devisTemplate", context);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);

            return outputStream.toByteArray();
        }catch (Exception e)
        {
            throw new RuntimeException(e.getMessage());
        }

    }
    public byte[] generateSituationCompte(Long compteId,Date from,Date to) {
        try {
            Client client = clientRepo.findById(compteId).orElse(null);
            ApplicationConst applicat = applicationRepo.findById(1L).get();
            List<OperationCompteDTO> etatCompteByIntervale = gestionClient.getEtatCompteByIntervale(compteId, from, to);
            Map<String,Object> model=new HashMap<>();
            model.put("ice",applicat.getIce());
            model.put("rc",applicat.getRc());
            model.put("patente",applicat.getPatente());
            model.put("cnss",applicat.getCnss());
            model.put("idenIf",applicat.getIdentifinatFiscal());
            model.put("compte",applicat.getCompteBancaire());
            model.put("siege",applicat.getSiege());
            model.put("tele",applicat.getTelephone());
            model.put("fix",applicat.getFixe());
            model.put("companyName",applicat.getNom());
            model.put("companyAddress",applicat.getAddresse());
            model.put("companyPhone",applicat.getTelephone());
            model.put("companyEmail",applicat.getTelephone());
            model.put("clientName",client.getNomComplet());
            model.put("clientAddress",client.getAddresse());
            model.put("clientEmail",client.getAddresseMail());
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String formattedDate = sdf.format(new Date());
            model.put("date",formattedDate);
            model.put("dateFrom",sdf.format(from));
            model.put("dateTo",sdf.format(to));
            //model.put("invoiceNumber",devis.getDevisId());
            //model.put("totalHT",devis.getTotalApayer());
            //model.put("tva",0.25);
            //model.put("totalTTC",devis.getTotalApayer());
            //model.put("totalText",devis.getTotalApayerEnLettre());
            model.put("invoice",etatCompteByIntervale);
            Context context = new Context();
            context.setVariables(model);
            String html = templateEngine.process("situationCompte", context);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);

            return outputStream.toByteArray();
        }catch (Exception e)
        {
            throw new RuntimeException(e.getMessage());
        }

    }

    public byte[] generateSituationCompteFournisseur(Long fournisseurId,Date from,Date to) {
        try {
            Optional<Fournisseur> fournisseur = fournisseurRepo.findById(fournisseurId);
            if(!fournisseur.isPresent())
                throw new InventaireException("Fournisseur not found");
            List<OperationFournisseur> alloperationFournisseur = operationFournisseurRepo.findAllByFournisseur_FournisseurId(fournisseurId,from,to);
            ApplicationConst applicat = applicationRepo.findById(1L).get();
            Map<String,Object> model=new HashMap<>();
            model.put("ice",applicat.getIce());
            model.put("rc",applicat.getRc());
            model.put("patente",applicat.getPatente());
            model.put("cnss",applicat.getCnss());
            model.put("idenIf",applicat.getIdentifinatFiscal());
            model.put("compte",applicat.getCompteBancaire());
            model.put("siege",applicat.getSiege());
            model.put("tele",applicat.getTelephone());
            model.put("fix",applicat.getFixe());
            model.put("companyName",applicat.getNom());
            model.put("companyAddress",applicat.getAddresse());
            model.put("companyPhone",applicat.getTelephone());
            model.put("companyEmail",applicat.getTelephone());
            model.put("clientName",fournisseur.get().getNomComplet());
            model.put("clientEmail",fournisseur.get().getMail());
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String formattedDate = sdf.format(new Date());
            model.put("date",formattedDate);
            model.put("dateFrom",sdf.format(from));
            model.put("dateTo",sdf.format(to));
            //model.put("invoiceNumber",devis.getDevisId());
            //model.put("totalHT",devis.getTotalApayer());
            //model.put("tva",0.25);
            //model.put("totalTTC",devis.getTotalApayer());
            //model.put("totalText",devis.getTotalApayerEnLettre());
            model.put("invoice",alloperationFournisseur);
            Context context = new Context();
            context.setVariables(model);
            OperationFournisseur operationFournisseur=new OperationFournisseur();
            String html = templateEngine.process("situationCompteFournisseur", context);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);

            return outputStream.toByteArray();
        }catch (Exception e)
        {
            throw new RuntimeException(e.getMessage());
        }

    }
    public byte[] generateOperationService(OperationService operationService){
        try {
            List<DetailsOperationService> allByOperationService_operationServiceId = detailsOperationServiceRepo.findAllByOperationService_OperationServiceId(operationService.getOperationServiceId());
            ApplicationConst applicat = applicationRepo.findById(1L).get();
            Map<String,Object> model=new HashMap<>();
            model.put("ice",applicat.getIce());
            model.put("rc",applicat.getRc());
            model.put("patente",applicat.getPatente());
            model.put("cnss",applicat.getCnss());
            model.put("idenIf",applicat.getIdentifinatFiscal());
            model.put("compte",applicat.getCompteBancaire());
            model.put("siege",applicat.getSiege());
            model.put("tele",applicat.getTelephone());
            model.put("fix",applicat.getFixe());
            model.put("companyName",applicat.getNom());
            model.put("companyAddress",applicat.getAddresse());
            model.put("companyPhone",applicat.getTelephone());
            model.put("companyEmail",applicat.getTelephone());
            model.put("clientName",operationService.getClient().getNomComplet());
            model.put("clientAddress",operationService.getClient().getAddresse());
            model.put("clientEmail",operationService.getClient().getAddresseMail());
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String formattedDate = sdf.format(operationService.getDate());
            model.put("invoiceDate",formattedDate);
            model.put("invoiceNumber",operationService.getOperationServiceId());
            model.put("totalHT",operationService.getTotalApayer() - (operationService.getTotalApayer() * applicat.getTauxTvaService()));
            model.put("tva",applicat.getTauxTvaService());
            model.put("totalTTC",operationService.getTotalApayer());
            model.put("totalText",converterChiffreToLettre.convert(operationService.getTotalApayer()));
            model.put("invoice",allByOperationService_operationServiceId);
            Context context = new Context();
            context.setVariables(model);
            String html = templateEngine.process("operationService", context);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);

            return outputStream.toByteArray();
        }catch (Exception e)
        {
            throw new RuntimeException(e.getMessage());
        }

    }

}
