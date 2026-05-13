/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 *
 * @author HP ELITEBOOK
 */
public class DateTraitement {

    public static String dateToStringDdMmYyyy(Date dt) {
        String dateString = "0000-00-00";
        //
        DateFormat dfm = new SimpleDateFormat("yyyy-MM-dd");
        dateString = dfm.format(dt);
        //
        return dateString;

    }
    public static String dateToStringDdMmYyyyAffichage(Date dt) {
        String dateString = "00-00-0000";
        //
        DateFormat dfm = new SimpleDateFormat("dd-MM-yyyy");
        dateString = dfm.format(dt);
        //
        return dateString;

    }

    public static String dateToStringDdMmYyyyHhMmSs(Date dt) {
        String dateString = "0000-00-00 00:00 ";
        //
        DateFormat dfm = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        dateString = dfm.format(dt);
        //
        return dateString;

    }

//      public static long calculerNombreJours(Date dateBDD) {
//        //
//        if (dateBDD == null) {
//            throw new RuntimeException("La date provenant de la base de données est nulle !");
//        }
//        //
//        LocalDate dateLocal = dateBDD.toLocalDate(); // 🔥 conversion obligatoire
//        LocalDate dateAujourdhui = LocalDate.now();
//        long nbrJ = ChronoUnit.DAYS.between((Temporal) dateBDD, dateAujourdhui);
//        //
//        return nbrJ;
//    }
    public static long calculerNombreJours1(java.sql.Date dateBDD) {

        if (dateBDD == null) {
            throw new RuntimeException("Date nulle !");
        }

        LocalDate dateLocal = dateBDD.toLocalDate(); // 🔥 conversion obligatoire
        LocalDate aujourdHui = LocalDate.now();

        return ChronoUnit.DAYS.between(dateLocal, aujourdHui);
    }

    //
    public static long calculerNombreJours(Date dateBDD) {

        if (dateBDD == null) {
            throw new RuntimeException("La date est nulle !");
        }

        // 🔥 Conversion obligatoire
        // Conversion compatible java.util.Date ET java.sql.Date
        LocalDate dateLocal = new java.sql.Date(dateBDD.getTime()).toLocalDate();
        LocalDate aujourdHui = LocalDate.now();
        //
        return ChronoUnit.DAYS.between(dateLocal, aujourdHui);
    }
}
