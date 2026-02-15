import java.util.Scanner;
public class Exo4 {

    static int charToInt(char t) {
        char [] tab = {0,1,2,3,4,5,6,7,8,9};
        //if(tab.contains(t)){
        return t - '0';
        //}
        // return -1;
    }

    static int toPositiveInt(String s) {
        //int resultat = 0;

        /*for (int i = 0; i < s.length(); i++) {
            int puissance = charToInt(s.charAt(i));
            resultat = resultat * 10 + puissance;
        }
        return resultat;*/

        int size=s.length();
        int nbr=0;
        for(int i=size-1; i >= 0 ; i--){
            nbr = nbr + charToInt(s.charAt(size-i-1)) * (int)Math.pow(10,i);
        }
        return nbr;
        /*for (int i = s.length()-1; i >= 0; i--) {
            int puissance = charToInt(s.charAt(i));
            resultat = resultat * 10 + puissance;
        }*/
    }

    public static void main(String[] args) {
        String chaine = "2563";
        int valeur = toPositiveInt(chaine);
        System.out.println("La valeur entière de " + chaine + " est : " + valeur);
    }
}
