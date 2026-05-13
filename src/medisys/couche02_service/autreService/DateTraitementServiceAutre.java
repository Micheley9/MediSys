/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medisys.couche02_service.autreService;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * @author Lasourceplus
 */
public class DateTraitementServiceAutre {
    //

    public static Date StringToDate(String dateStr) {
        try {
            Format fmt = new SimpleDateFormat("yyyy-MM-dd");
            return (Date) fmt.parseObject(dateStr);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return (new Date());
    }

    public static String dateFr(LocalDateTime d) {
        DateTimeFormatter frFormat = DateTimeFormatter.ofPattern("EEE d MMM 'à' HH'h'mm", Locale.FRENCH);
        ZonedDateTime zdtParis = d.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneId.of("Europe/Paris"));
        return zdtParis.format(frFormat);
    }

    public static String dateHeureComplete(LocalDateTime d) {
        if (d == null) {
            return "";
        }

        // Le pattern pour jj/mm/aaaa à hh:mm:ss
        DateTimeFormatter frFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy 'à' HH:mm:ss", Locale.FRENCH);

        // On garde ta logique de fuseau horaire si tu travailles avec Paris
        ZonedDateTime zdtParis = d.atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneId.of("Europe/Paris"));

        return zdtParis.format(frFormat);
    }

    public static String DateAjourdhui() {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");
            ladate = dtf.format(new Date());
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String NumeroDateAjourdhui() {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("dd");
            ladate = dtf.format(new Date());
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String AnneeMoisNow() {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("yyMM");
            ladate = dtf.format(new Date());
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateProchaineParNombreJour(Date dat, int NbreJour) {
        String ladate = "";
        try {
            //
            String ladate01 = DateFrormatage(dat);
            //
            ladate = DateDonnee(ladate01, NbreJour);
            //
        } catch (Exception e) {
        }
        return ladate;
    }

    public static String PremiereDateDelaSemaine(Date dat) {
        String ladate = "";
        try {
            //
            int numeroDuJour = NombreJourNom(dat);
            int nbreJour = -(numeroDuJour - 1);
            //
            String ladate01 = DateFrormatage(dat);
            //
            ladate = DateDonnee(ladate01, nbreJour);
            //
        } catch (Exception e) {
        }
        return ladate;
    }

    public static String DerniereDateDelaSemaine(Date dat) {
        String ladate = "";
        try {
            //
            int numeroDuJour = NombreJourNom(dat);
            int nbreJour = (7 - numeroDuJour);
            //
            String ladate01 = DateFrormatage(dat);
            //
            ladate = DateDonnee(ladate01, nbreJour);
            //
        } catch (Exception e) {
        }
        return ladate;
    }

    public static String DateDonnee(String DateDepart, int NbreJrEcart) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");
            Calendar c = Calendar.getInstance();
            c.setTime(dtf.parse(DateDepart));
            c.add(Calendar.DATE, NbreJrEcart);
            ladate = dtf.format(c.getTime());
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateFrormatage(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateFrormatageJjMmAaaa(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("dd/MM/yyyy");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateFrormatageJjMmAaaaHhMmSs(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("ddMMyyyy.HHmmss");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateFrormatageJjMmAaaaHhMmSs_Autre(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("dd.MM.yyyy-HH:mm:ss");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static String DateFrormatMoisAnnee(Date dat) {
        String ladate = "";
        try {
            DateFormat dtf = new SimpleDateFormat("yyyy-MM");
            ladate = dtf.format(dat);
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return ladate;
    }

    public static boolean Date1AvantDate2(String Date1, String Date2) {
        boolean isSup = false;
        try {
            DateFormat dtf = new SimpleDateFormat("dd/MM/yyyy");
            Date dt1 = dtf.parse(Date1);
            Date dt2 = dtf.parse(Date2);
            if (dt1.compareTo(dt2) < 0) {
                isSup = true;
            }
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return isSup;
    }

    public static boolean Date1ApresDate2(String Date1, String Date2) {
        boolean isInf = false;
        try {
            DateFormat dtf = new SimpleDateFormat("dd/MM/yyyy");
            Date dt1 = dtf.parse(Date1);
            Date dt2 = dtf.parse(Date2);
            if (dt1.compareTo(dt2) > 0) {
                isInf = true;
            }
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return isInf;
    }

    public static boolean Date1EgaleDate2(String Date1, String Date2) {
        boolean isEgal = false;
        try {
            DateFormat dtf = new SimpleDateFormat("dd/MM/yyyy");
            Date dt1 = dtf.parse(Date1);
            Date dt2 = dtf.parse(Date2);
            if (dt1.compareTo(dt2) == 0) {
                isEgal = true;
            }
        } catch (Exception ex) {
//            messageErreur = ex.getMessage();
        }
        return isEgal;
    }

    private static int NombreJourNom(Date dat) {
        int nbrJ = 1;
        try {
            //
            String dateString = "" + dat;
            String nomJ = dateString.split(" ")[0];
            //
            switch (nomJ) {
                case "Mon": {
                    nbrJ = 1;
                    break;
                }
                case "Tue": {
                    nbrJ = 2;
                    break;
                }
                case "Wed": {
                    nbrJ = 3;
                    break;
                }
                case "Thu": {
                    nbrJ = 4;
                    break;
                }
                case "Fri": {
                    nbrJ = 5;
                    break;
                }
                case "Sat": {
                    nbrJ = 6;
                    break;
                }
                case "Sun": {
                    nbrJ = 7;
                    break;
                }
            }
        } catch (Exception e) {
        }
        return nbrJ;
    }

    public static String nomJourFromDate(Date dat) {
        String nbrJ = "Lundi";
        try {
            //
            String dateString = "" + dat;
            String nomJ = dateString.split(" ")[0];
            //
            switch (nomJ) {
                case "Mon": {
                    nbrJ = "Lundi";
                    break;
                }
                case "Tue": {
                    nbrJ = "Mardi";
                    break;
                }
                case "Wed": {
                    nbrJ = "Mercredi";
                    break;
                }
                case "Thu": {
                    nbrJ = "Jeudi";
                    break;
                }
                case "Fri": {
                    nbrJ = "Vendredi";
                    break;
                }
                case "Sat": {
                    nbrJ = "Samedi";
                    break;
                }
                case "Sun": {
                    nbrJ = "Dimanche";
                    break;
                }
            }
        } catch (Exception e) {
        }
        return nbrJ;
    }

    public static int dateAge(java.util.Date laDate) {
        if (laDate == null) {
            return 0;
        }

        java.time.LocalDate naissance = new java.sql.Date(laDate.getTime()).toLocalDate();
        java.time.LocalDate aujourdhui = java.time.LocalDate.now();

        return java.time.Period.between(naissance, aujourdhui).getYears();
    }

    public static String formaterDateSimple(LocalDateTime dateHeure) {
        if (dateHeure == null) {
            return ""; // Ou "" selon ton choix
        }

        // Définir le format souhaité : jour/mois/année
        DateTimeFormatter formateur = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Retourner la date formatée
        return dateHeure.format(formateur);
    }
}
