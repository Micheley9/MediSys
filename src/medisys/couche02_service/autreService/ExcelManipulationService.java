/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medisys.couche02_service.autreService;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileSystemView;
import static medisys.couche02_service.autreService.DateTraitementServiceAutre.dateFr;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author Lasourceplus
 */
public class ExcelManipulationService {

    public static void genererUnFichierExcelAvecPulisieursTab(List<Object[][]> dataList, List<String> titreList, String nomFichier) {
        try {

            //Blank workbook
            XSSFWorkbook workbook = new XSSFWorkbook();
            //
            XSSFCellStyle style = workbook.createCellStyle();
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            //Create a blank sheet
            XSSFSheet[] sheetTab = new XSSFSheet[dataList.size()];
//            XSSFSheet sheet = workbook.createSheet(titreFic);

            int i = 0;
            //
            for (XSSFSheet sheet : sheetTab) {
                //
                Object[][] data = dataList.get(i);
                sheet = workbook.createSheet(titreList.get(i));
                //
                //Iterate over data and write to sheet
                int rownum = 0;
                for (Object[] dataLine : data) {
                    Row row = sheet.createRow(rownum++);
                    int colNum = 0;
                    for (Object field : dataLine) {
                        sheet.autoSizeColumn(colNum, true);

                        Cell cell = row.createCell(colNum++);
                        if (field instanceof String) {
                            cell.setCellValue((String) field);
                        }
                        if (field instanceof Integer) {
                            cell.setCellValue((Integer) field);
                        }
                        if (field instanceof Date) {
                            cell.setCellValue(DateFrormat_DD_MM_YYYY((Date) field));

                        }
                        if (field instanceof Long) {
                            cell.setCellValue((Long) field);
                        }
                        //                

                        cell.setCellStyle(style);
                    }
//            ii++;
                }
                //
                i++;
            }
            //

            //Write the workbook in file system
            String mesDocumentsPath = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            String dossierAcreerPath = mesDocumentsPath + "/Dossier_Excel_Las";
            String fichierAcreerPath = dossierAcreerPath + "/" + nomFichier + "_"
                    + DateFrormat_DDMMYYYYHHMMSS(new Date())
                    + ".xlsx";

            ////            String fichierAcreerPath = "Dossier_Excel_Las" + "/" + titreFic + "_"
////                    + DateFrormat_DDMMYYYYHHMMSS(new Date())
////                    + ".xlsx";
            //
            File dossier = new File(dossierAcreerPath);
            //
            dossier.setWritable(true);
            dossier.mkdir();
            //
            FileOutputStream out = new FileOutputStream(
                    new File(fichierAcreerPath));
            workbook.write(out);
            out.close();
            //        
            System.out.println(fichierAcreerPath);
            //
            //
            Desktop desktop = Desktop.getDesktop();
            File fichier = new File(fichierAcreerPath);
            desktop.open(fichier);
            //
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans genererUnFichierExcel() ::: " + e.getMessage());
        }

    }

    public static void genererUnFichierExcelAvecTab(Object[][] data, String titreFic) {
        try {

            //Blank workbook
            XSSFWorkbook workbook = new XSSFWorkbook();

            //Create a blank sheet
            XSSFSheet sheet = workbook.createSheet(titreFic);

            XSSFCellStyle style = workbook.createCellStyle();
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            //
            //Iterate over data and write to sheet
            
            int rownum = 0;
            for (Object[] dataLine : data) {
                Row row = sheet.createRow(rownum++);
                int colNum = 0;
                for (Object field : dataLine) {
                    sheet.autoSizeColumn(colNum, true);

                    Cell cell = row.createCell(colNum++);
                    if (field instanceof String) {
                        cell.setCellValue((String) field);
                    } else if (field instanceof Number) {
                        // Gère Long, Integer, Double, Float d'un seul coup !
                        cell.setCellValue(((Number) field).doubleValue());
                    } else if (field instanceof java.util.Date) {
                        cell.setCellValue(DateFrormat_DD_MM_YYYY((Date) field));
                    } else if (field instanceof java.time.LocalDateTime) {
                        // Si tu utilises LocalDateTime, convertis-le en String ou Date
                        cell.setCellValue(dateFr((java.time.LocalDateTime) field));
                    }

                    cell.setCellStyle(style);
                }
//            ii++;
            }
            //Write the workbook in file system
            String mesDocumentsPath = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            String dossierAcreerPath = mesDocumentsPath + "/Dossier_Excel_Las";
            String fichierAcreerPath = dossierAcreerPath + "/" + titreFic + "_"
                    + DateFrormat_DDMMYYYYHHMMSS(new Date())
                    + ".xlsx";

            File dossier = new File(dossierAcreerPath);
            //
            dossier.setWritable(true);
            dossier.mkdir();
            //
            FileOutputStream out = new FileOutputStream(
                    new File(fichierAcreerPath));
            workbook.write(out);
            out.close();
            //        
            System.out.println(fichierAcreerPath);
            //
            //
            Desktop desktop = Desktop.getDesktop();
            File fichier = new File(fichierAcreerPath);
            desktop.open(fichier);
            //
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans genererUnFichierExcel() ::: " + e.getMessage());
        }

    }

    public static void genererUnFichierExcel(Map<String, Object[]> data, String titreFic) {
        try {

            //Blank workbook
            XSSFWorkbook workbook = new XSSFWorkbook();

            //Create a blank sheet
            XSSFSheet sheet = workbook.createSheet(titreFic);

            XSSFCellStyle style = workbook.createCellStyle();
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            //
            //Iterate over data and write to sheet
            Set<String> keyset = data.keySet();
            int rownum = 0;
            for (String key : keyset) {
                Row row = sheet.createRow(rownum++);
                Object[] objArr = data.get(key);
                int cellnum = 0;
                for (Object obj : objArr) {
                    sheet.autoSizeColumn(cellnum, true);
                    Cell cell = row.createCell(cellnum);
                    cell.setCellStyle(style);

                    if (obj instanceof String) {
                        cell.setCellValue((String) obj);
                    } else if (obj instanceof Integer) {
                        cell.setCellValue((Integer) obj);
                    }
                    if (obj instanceof Date) {
                        cell.setCellValue(DateFrormat_DD_MM_YYYY((Date) obj));

                    }
                    if (obj instanceof Long) {
                        cell.setCellValue((Long) obj);
                    }
                    //
                    cellnum++;
                }
            }
            //Write the workbook in file system
            String mesDocumentsPath = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            String dossierAcreerPath = mesDocumentsPath + "/Dossier_Excel_Las";
            String fichierAcreerPath = dossierAcreerPath + "/" + titreFic + "_"
                    + DateFrormat_DDMMYYYYHHMMSS(new Date())
                    + ".xlsx";
            //
            File dossier = new File(dossierAcreerPath);
            dossier.mkdir();
            //
            FileOutputStream out = new FileOutputStream(
                    new File(fichierAcreerPath));
            workbook.write(out);
            out.close();
            //        
            System.out.println(fichierAcreerPath);
            //
            //
            Desktop desktop = Desktop.getDesktop();
            File fichier = new File(fichierAcreerPath);
            desktop.open(fichier);
            //
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans genererUnFichierExcel() ::: " + e.getMessage());
        }

    }

    public static void genererUnFichierExcelDepuisJTable(javax.swing.JTable table, String titreFic) {
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet(titreFic);

            // Style pour les bordures
            XSSFCellStyle style = workbook.createCellStyle();
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);

            // 1. Création de l'en-tête (Noms des colonnes de la JTable)
            Row headerRow = sheet.createRow(0);
            for (int i = 1; i < table.getColumnCount() - 1; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(table.getColumnName(i));
                cell.setCellStyle(style); // On peut ajouter un style gras ici si on veut
            }

            // 2. Remplissage des données (Lignes de la JTable)
            for (int i = 0; i < table.getRowCount(); i++) {
                Row row = sheet.createRow(i + 1); // +1 car la ligne 0 est l'en-tête
                for (int j = 1; j < table.getColumnCount() - 1; j++) {
                    Cell cell = row.createCell(j);
                    Object field = table.getValueAt(i, j);

                    if (field != null) {
                        if (field instanceof String) {
                            cell.setCellValue((String) field);
                        } else if (field instanceof Integer) {
                            cell.setCellValue((Integer) field);
                        } else if (field instanceof Long) {
                            cell.setCellValue((Long) field);
                        } else if (field instanceof Double) {
                            cell.setCellValue((Double) field);
                        } else if (field instanceof Date) {
                            // Utilise ta méthode de formatage existante
                            cell.setCellValue(DateFrormat_DD_MM_YYYY((Date) field));
                        } else {
                            cell.setCellValue(field.toString());
                        }
                    }
                    cell.setCellStyle(style);
                    sheet.autoSizeColumn(j); // Ajuste la largeur de colonne
                }
            }

            // 3. Gestion du fichier et du dossier
            String mesDocumentsPath = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            String dossierAcreerPath = mesDocumentsPath + File.separator + "Dossier_Excel_Las";

            File dossier = new File(dossierAcreerPath);
            if (!dossier.exists()) {
                dossier.mkdirs();
            }

            String fichierAcreerPath = dossierAcreerPath + File.separator + titreFic + "_"
                    + DateFrormat_DDMMYYYYHHMMSS(new Date()) + ".xlsx";

            // 4. Écriture physique
            try (FileOutputStream out = new FileOutputStream(new File(fichierAcreerPath))) {
                workbook.write(out);
            }

            // 5. Ouverture automatique
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(new File(fichierAcreerPath));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans l'export Excel : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static String DateFrormat_DD_MM_YYYY(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("dd/MM/yyyy");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateFrormat_DDMMYYYYHHMMSS(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("ddMMyyyy.hhmmss");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

}
