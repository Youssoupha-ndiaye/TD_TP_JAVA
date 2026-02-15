import java.util.Scanner;

public class EXO1 {
        public static void main(String[] args) {
        String test = "aaabbcbbaad";

        System.out.println("La chaîne originale : " + test);
        System.out.println("1) Supprimer doublons : " + Delete_doublon(test));
        System.out.println("2) Nombre de séquences : " + nb_sequenceIdentiques(test));
        System.out.println("3) Contient une séquence ? " + Contains_seq(test));
        System.out.println("4) Longueur max séquence : " + Longeur_max_seq(test));
        System.out.println("5) Moyenne longueurs séquences : " + Longueur_moyenne(test));
    }

    public static String Delete_doublon(String chaine) {
        if (chaine.isEmpty()) return "";
        StringBuilder resultat = new StringBuilder();
        resultat.append(chaine.charAt(0)); 

        for (int i = 1; i < chaine.length(); i++) {
            if (chaine.charAt(i) != chaine.charAt(i - 1)) {
                resultat.append(chaine.charAt(i));
            }
        }
        return resultat.toString();
    }

    public static int nb_sequenceIdentiques(String chaine) {
        if (chaine.length() < 2) return 0;
        int count = 0;
        int longueur = 1;

        for (int i = 1; i < chaine.length(); i++) {
            if (chaine.charAt(i) == chaine.charAt(i - 1)) {
                longueur++;
            } else {
                if (longueur >= 2) count++;
                longueur = 1;
            }
        }
        if (longueur >= 2) count++;
        return count;
    }

    public static boolean Contains_seq(String chaine) {
        if (chaine.length() < 2) return false;

        for (int i = 1; i < chaine.length(); i++) {
            if (chaine.charAt(i) == chaine.charAt(i - 1)) {
                return true;
            }
        }
        return false;
    }

    public static int Longeur_max_seq(String chaine) {
        if (chaine.isEmpty()) return 0;

        int max = 1;
        int courant = 1;

        for (int i = 1; i < chaine.length(); i++) {
            if (chaine.charAt(i) == chaine.charAt(i - 1)) {
                courant++;
                if (courant > max) max = courant;
            } else {
                courant = 1;
            }
        }

        return (max >= 2) ? max : 0;
    }

    public static double Longueur_moyenne(String chaine) {
        if (chaine.length() < 2) return 0;

        int somme = 0;
        int nbSeq = 0;
        int longueur = 1;

        for (int i = 1; i < chaine.length(); i++) {
            if (chaine.charAt(i) == chaine.charAt(i - 1)) {
                longueur++;
            } else {
                if (longueur >= 2) {
                    somme += longueur;
                    nbSeq++;
                }
                longueur = 1;
            }
        }

        if (longueur >= 2) {
            somme += longueur;
            nbSeq++;
        }

        if (nbSeq == 0) return 0;
        return (double) somme / nbSeq;
    }

}
