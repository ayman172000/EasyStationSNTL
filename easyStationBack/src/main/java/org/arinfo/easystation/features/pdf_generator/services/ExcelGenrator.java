package org.arinfo.easystation.features.pdf_generator.services;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.arinfo.easystation.features.core.dto.request.VignetteReq;
import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.entities.Product;
import org.arinfo.easystation.features.core.entities.Vignette;
import org.arinfo.easystation.features.core.repository.ApplicationRepo;
import org.arinfo.easystation.features.core.repository.ProduitRepo;
import org.arinfo.easystation.features.core.repository.VignetteRepo;

import org.arinfo.easystation.features.ventes.exceptions.VenteException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;

import static com.fasterxml.jackson.databind.type.LogicalType.DateTime;

@Service
@Slf4j
@Transactional
public class ExcelGenrator {

    VignetteRepo vignetteRepo;
    ProduitRepo produitRepo;

    ApplicationRepo applicationRepo;
    @Value("${CheminStockageFileSntl}")
    String path;
    @Value("${file_gabariPath}")
    String fileGabariPath;

    ApplicationConst params;


    public ExcelGenrator(VignetteRepo vignetteRepo, ProduitRepo produitRepo, ApplicationRepo applicationRepo) {
        this.vignetteRepo = vignetteRepo;
        this.produitRepo = produitRepo;
        this.applicationRepo = applicationRepo;
    }

    public void invokeCreateFileSNTLInvoice(Long numeroFacture) throws IOException, VenteException {
        this.params = applicationRepo.findById(1L).get();
        CreateDirectory(this.path + "/" + LocalDate.now());
        List<Vignette> allNotFactured = vignetteRepo.getAllNotFactured();
        if (allNotFactured.isEmpty())
            throw new VenteException("aucune vignette n'est disponible pour le moments");
        double ceil = Math.ceil(Double.valueOf(allNotFactured.size() / 25.0));
        numeroFacture--;
        for (int i = 1; i <= ceil; i++) {
            numeroFacture++;
            int fin = vignetteRepo.getAllNotFactured().size() >= 25 ? 25 : vignetteRepo.getAllNotFactured().size();
            List<Vignette> subList = vignetteRepo.getAllNotFactured().subList(0, fin);
            genereteFile(subList, numeroFacture);
            createTxtFile(this.path + "/" + LocalDate.now() + "/file" + System.currentTimeMillis() + ".txt", subList, numeroFacture);
        }

    }

    public void genereteFile(List<Vignette> vignettes, Long numFacture) throws IOException {
        try {

            FileInputStream templateInputStream = new FileInputStream(fileGabariPath);
            Workbook workbook = new XSSFWorkbook(templateInputStream);

            // Récupérez la feuille de travail (ou créez-en une nouvelle)
            Sheet sheet = workbook.getSheetAt(0); // Utilisez l'index de la feuille ou son nom
            Row row = null;
            Cell cell = null;
            // Modifiez les données au besoin
            row = sheet.getRow(0); // Par exemple, accédez à la ligne 6 (commence à 0)
            cell = row.getCell(6); // Accédez à la cellule A6
            SimpleDateFormat dateFormater = new SimpleDateFormat("dd/MM/yyyy");

            cell.setCellValue("DATE FACTURE " + dateFormater.format(new Date()));

            row = sheet.getRow(1); // Par exemple, accédez à la ligne 6 (commence à 0)
            cell = row.getCell(3); // Accédez à la cellule A6
            cell.setCellValue(params.getNumeroAgrementSntl());

            row = sheet.getRow(2); // Par exemple, accédez à la ligne 6 (commence à 0)
            cell = row.getCell(3); // Accédez à la cellule A6
            cell.setCellValue(params.getNomAgrementSntl());


            row = sheet.getRow(0);
            cell = row.getCell(9);
            cell.setCellValue("FACTURE N° " + numFacture);
            // Votre code pour remplir la feuille de travail avec 25 éléments de données


            int k = 0;
            int fin = vignettes.size() == 25 ? 30 - 5 : vignettes.size();
            for (int i = 5; i < fin + 5; i++) {
                for (int j = 0; j < 11; j++) {
                    row = sheet.getRow(i);
                    cell = row.getCell(j);
                    cell.setCellValue(Math.random());
                    switch (j) {
                        case (0):
                            cell.setCellValue(vignettes.get(k).getNULERO_BON());
                            break;
                        case (1):
                            cell.setCellValue(vignettes.get(k).getDATE_BON());
                            break;
                        case (2):
                            cell.setCellValue(vignettes.get(k).getMATRICULE());
                            break;
                        case (3):
                            cell.setCellValue(vignettes.get(k).getKILOMETRAGE());
                            break;
                        case (4):
                            //TODO NAME
                            cell.setCellValue(vignettes.get(k).getPRODUIT());
                            break;
                        case (5):
                            cell.setCellValue(vignettes.get(k).getQUANTITE());
                            break;
                        case (6):
                            cell.setCellValue(vignettes.get(k).getPRIX_UNITAIRE());
                            break;
                        case (7):
                            cell.setCellValue(vignettes.get(k).getMONTANT_BRUT());
                            break;
                        case (8):
                            cell.setCellValue(vignettes.get(k).getMONTANT_BRUT() * vignettes.get(k).getREMISE());
                            break;
                        case (9):
                            cell.setCellValue(vignettes.get(k).getMONTANT_BRUT() - (vignettes.get(k).getMONTANT_BRUT() * vignettes.get(k).getREMISE()));
                            break;
                        case (10):
                            cell.setCellValue(vignettes.get(k).getMONTANT_VIGNETTE());
                            break;
                        default:
                            break;
                    }
                }
                this.setFactured(vignettes.get(k));
                k++;
            }
            // Créez un flux de sortie pour écrire le fichier Excel résultant
            String cheminDestination = this.path + "/" + LocalDate.now() + "/facture_" + System.currentTimeMillis() + ".xlsx";
            FileOutputStream fileOutputStream = new FileOutputStream(cheminDestination);
            workbook.write(fileOutputStream);
            workbook.close();
            fileOutputStream.close();
            templateInputStream.close();
            log.info("facture SNTL créé avec succès à l'emplacement : {}", cheminDestination);

        } catch (IOException e) {
            log.error("Erreur lors de la création du fichier Excel.");
            throw e;
        }
    }

    public Vignette saveVignette(VignetteReq req) throws Exception {
       // Optional<Vignette> byNULEROBon = vignetteRepo.findByNULERO_BON(req.getNULERO_BON());
        //if(byNULEROBon.isPresent())
            //throw new VenteException("Vignette déjà saisie");
        Optional<Product> byId = produitRepo.findById((long) req.getPRODUIT());
        double remise = 0;
        String codeProduit = "";
        if (req.getPRODUIT() == 0) {
            remise = 0.05;
            codeProduit = "190";
        }
        if (req.getPRODUIT() == -1) {
            remise = 0.02;
            codeProduit = "160";
        } else {
            if (byId.isPresent()) {
                remise = byId.get().getRemiseSntl();
                codeProduit = byId.get().getCodeSntl();
            }
        }
        return vignetteRepo.save(Vignette.builder()
                .avecTimber(req.isAvecTimber())
                //floor instead math ceil
                .MONTANT_VIGNETTE(nearestMultipleOfTen(req.getQUANTITE() * req.getPRIX_U()))
                .DATE_BON(req.getDATE_BON())
                .factured(false)
                .KILOMETRAGE(req.getKILOMETRAGE())
                .PRODUIT(codeProduit)
                .NULERO_BON(req.getNULERO_BON())
                .PRIX_UNITAIRE(req.getPRIX_U())
                // exact
                .MONTANT_BRUT(req.getQUANTITE() * req.getPRIX_U())
                .REMISE(remise)
                .MATRICULE(req.getMATRICULE())
                .QUANTITE(req.getQUANTITE())
                // exact
                .MONTANT_NET(Math.ceil(req.getQUANTITE() * req.getPRIX_U()))
                .build());
    }

    private double nearestMultipleOfTen(double val) {
        return Math.round(val / 10.0) * 10.0;
    }

    public Vignette setFactured(Vignette vignette) {
        vignette.setFactured(!vignette.getFactured());
        vignetteRepo.save(vignette);
        return vignette;
    }

    public Boolean CreateDirectory(String directoryPath) {

        // Créez un objet File pour le dossier
        File directory = new File(directoryPath);

        // Vérifiez si le dossier n'existe pas déjà
        if (!directory.exists()) {
            // Créez le dossier
            if (directory.mkdir()) {
                log.info("Le dossier a été créé avec succès: {}", directory);
                return true;
            } else {
                log.error("Impossible de créer le dossier: {}", directory);
                return false;
            }
        } else {
            log.info("Le dossier existe déjà: {}", directory);
            return true;
        }
    }

    public void createTxtFile(String filePath, List<Vignette> vignettes, Long numeroFacture) throws IOException {
        // Spécifiez le chemin du fichier texte

        try {
            // Créez un FileWriter pour écrire dans le fichier (si le fichier n'existe pas, il sera créé)
            FileWriter writer = new FileWriter(filePath);
            double montant = 0;
            for (int i = 0; i < vignettes.size(); i++) {
                montant = montant + (vignettes.get(i).getMONTANT_BRUT() - (vignettes.get(i).getMONTANT_BRUT() * vignettes.get(i).getREMISE()));
                //TODO GET FROM APPS CONST
                String value1 = "0"; //1
                String value2 = params.getNumeroAgrementSntl();//2
                String value3 = addLeadingZeros(numeroFacture.toString(), 6); // 6
                //2021-12-06
                SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy/MM/dd");
                String value4 = dateFormater.format(new Date());
                value4 = value4.substring(5, 7) + value4.substring(0, 4);//6
                String value = vignettes.get(i).getDATE_BON().substring(8, 10) + vignettes.get(i).getDATE_BON().substring(5, 7) + vignettes.get(i).getDATE_BON().substring(0, 4);//8
                String matriculeDecimal=vignettes.get(i).getMATRICULE().replaceAll("[a-zA-Z]", "");
                String matriculeAlphabet = vignettes.get(i).getMATRICULE().replaceAll("[^a-zA-Z]", "");
                String value5 = addLeadingZeros(matriculeDecimal, 8-matriculeAlphabet.length());
                value5 = matriculeAlphabet + value5;//8
                String value6 = addLeadingZeros(vignettes.get(i).getNULERO_BON(), 8);
                String value7 = vignettes.get(i).getPRODUIT();
                String value8 = addLeadingZeros(String.valueOf((int) (vignettes.get(i).getQUANTITE() * 100)), 6);
                String value9 = addZeros(String.valueOf((int) (vignettes.get(i).getPRIX_UNITAIRE() * 10000)), 6);
                String value10 = String.format(addLeadingZeros(String.valueOf((int) (vignettes.get(i).getMONTANT_VIGNETTE() * 100)), 7));
                String value11 = String.format(addLeadingZeros(vignettes.get(i).getKILOMETRAGE(), 6));

                // Écrivez les valeurs formatées dans le fichier
                writer.write(value1);
                writer.write(value2);
                writer.write(value3);
                writer.write(value4);
                writer.write(value);
                writer.write(value5);
                writer.write(value6);
                writer.write(value7);
                writer.write(value8);
                writer.write(value9);
                writer.write(value10);
                writer.write(value11);

                writer.write("\n");
            }

            writer.write("1" + params.getNumeroAgrementSntl() + addLeadingZeros(numeroFacture.toString(), 6) + addLeadingZeros(LocalDate.now().getMonthValue() + "", 2) + "" + LocalDate.now().getYear() + " ".repeat(61));
            DecimalFormat df = new DecimalFormat("##.##");
            String formatted = df.format(montant);
            formatted = formatted.replace(",", ".");
            writer.write(addLeadingZeros(String.valueOf(Double.valueOf(formatted) * 100).substring(0, String.valueOf(Double.valueOf(formatted) * 100).length() - 2), 15));
            //writer.write(addLeadingZeros(String.valueOf(montant),14));
            // Écrivez du contenu dans le fichier


            // N'oubliez pas de fermer le FileWriter pour libérer les ressources
            writer.close();

            log.info("Le texte a été écrit avec succès dans le fichier: {}", filePath);
        } catch (IOException e) {
            log.error("Une erreur s'est produite lors de l'écriture dans le fichier: {}", filePath);
            throw e;
        }
    }

    private static String addLeadingZeros(String value, int desiredLength) {
        int currentLength = value.length();
        if (currentLength < desiredLength) {
            int zerosToAdd = desiredLength - currentLength;
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < zerosToAdd; i++) {
                result.append("0");
            }
            result.append(value);
            return result.toString();
        } else {
            return value;
        }
    }

    private static String addZeros(String value, int desiredLength) {
        int currentLength = value.length();
        if (currentLength < desiredLength) {
            int zerosToAdd = desiredLength - currentLength;
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < zerosToAdd; i++) {
                result = new StringBuilder(result + "0");
            }
            result.append(value);
            return result.toString();
        } else {
            return value;
        }
    }


    public List<Vignette> getListVignette() {
        return vignetteRepo.getAll();
    }

    public void deleteVignette(Long vignetteId) throws Exception {
        Optional<Vignette> byId = vignetteRepo.findById(vignetteId);
        if (!byId.isPresent())
            throw new Exception("Vignette not found");
        vignetteRepo.deleteById(vignetteId);
    }


    public Vignette updateVignette(VignetteReq req, Long id) throws Exception {
        Optional<Vignette> vignette = vignetteRepo.findById(id);
        if (!vignette.isPresent())
            throw new Exception("Vignette not found");
        Optional<Product> byId = produitRepo.findById((long) req.getPRODUIT());
        double remise = 0;
        if (req.getPRODUIT() == 0)
            remise = 0.05;
        else {
            if (!byId.isPresent())
                throw new Exception("Produit introuvables");
            remise = byId.get().getRemiseSntl();
        }

        return vignetteRepo.save(Vignette.builder()
                .id(id)
                .avecTimber(req.isAvecTimber())
                .MONTANT_VIGNETTE(Math.ceil(req.getQUANTITE() * byId.get().getPrix()))
                .DATE_BON(req.getDATE_BON())
                .factured(vignette.get().getFactured())
                .KILOMETRAGE(req.getKILOMETRAGE())
                .PRODUIT(byId.get().getCodeSntl())
                .NULERO_BON(req.getNULERO_BON())
                .PRIX_UNITAIRE(byId.get().getPrix())
                .MONTANT_BRUT(req.getQUANTITE() * byId.get().getPrix())
                .REMISE(remise)
                .MATRICULE(req.getMATRICULE())
                .QUANTITE(req.getQUANTITE())
                .MONTANT_NET(Math.ceil(req.getQUANTITE() * byId.get().getPrix()))
                .build());
    }


    public Vignette getVignetteById(Long id) throws Exception {
        Optional<Vignette> byId = vignetteRepo.findById(id);
        if (!byId.isPresent())
            throw new Exception("Vignette not found");
        return byId.get();
    }
}
