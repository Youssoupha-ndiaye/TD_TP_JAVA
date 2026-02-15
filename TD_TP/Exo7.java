import java.util.Date;
import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Exo7 {
    public static void main(String[] args) throws InterruptedException {
        long millis = System.currentTimeMillis();
        long seconds = millis / 1000L;
        System.out.println("Millis depuis epoch: " + millis);
        System.out.println("Secondes depuis epoch: " + seconds);


        Date d = new Date(millis);
        System.out.println("Date (Date.toString()) : " + d);
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(millis);
        int jour_Semaine = c.get(Calendar.DAY_OF_WEEK); 
        int jour_Mois = c.get(Calendar.DAY_OF_MONTH);
        int mois = c.get(Calendar.MONTH); // 0 = janvier
        int annee = c.get(Calendar.YEAR);
        int heures = c.get(Calendar.HOUR_OF_DAY);
        int minutes = c.get(Calendar.MINUTE);
        int secondes = c.get(Calendar.SECOND);

        String[] moisNoms = {
            "janvier", "février", "mars", "avril", "mai", "juin",
            "juillet", "août", "septembre", "octobre", "novembre", "décembre"
        };
        String[] joursSemaineNoms = {
            "invalide", 
            "dimanche", "lundi", "mardi", "mercredi", "jeudi", "vendredi", "samedi"
        };

        System.out.println("Jour de la semaine (num): " + jour_Semaine + " -> " + joursSemaineNoms[jour_Semaine]);
        System.out.println("Jour du mois: " + jour_Mois);
        System.out.println("Mois (num, 0-based): " + mois + " -> " + moisNoms[mois]);
        System.out.println("Année: " + annee);
        System.out.println(String.format("Heure locale: %02d:%02d:%02d", heures, minutes, secondes));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String formatter = sdf.format(d);
        System.out.println("Date formatée (dd/MM/yyyy HH:mm:ss): " + formatter);
        SimpleDateFormat sdfISO = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");
        System.out.println("Format ISO-like: " + sdfISO.format(d));
    }
}
