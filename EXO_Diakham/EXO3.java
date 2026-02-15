import java.util.Scanner;

public class EXO3{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        String ligne,ligne1,ligne2;
        System.out.println("entrer une phrase");
        ligne = sc.nextLine();
        System.out.println("vous avez ecrit : " +ligne);
        int nb_mots;

        ligne1 = ligne.toLowerCase();
        System.out.println("vous avez ecrit : " +ligne1);

        ligne2 =ligne.replace(" ","");
        ligne2 = ligne2.toLowerCase();

        System.out.println("vous avez ecrit : " +ligne2);

        //un palindrome est une phrase qui se lit de la meme facon de gauche a droite et de droite a gauche
        String inverse="";
        for(int i=ligne2.length()-1;i>=0;i--){
            inverse = inverse + ligne2.charAt(i);
        }

        if(inverse.equals(ligne2)){
            System.out.println("c est un palindrome");
        }else{
            System.out.println("ce n est pas un palindrome");  
        } 

        System.out.println("---recuperer le nombre de mots ---");
        String[] mots = ligne.split(" ");
        nb_mots= mots.length;
        System.out.println("le nombre de mot est " +nb_mots);
        
        int nb_voyelle=0;
        int nb_consomme=0;
        for(int i=0; i < ligne2.length(); i++){
            if(ligne2.charAt(i)=='a' || ligne2.charAt(i)=='e' || ligne2.charAt(i)=='i' || ligne2.charAt(i)=='o' || ligne2.charAt(i)=='u' || ligne2.charAt(i)=='y'){
            System.out.println(ligne2.charAt(i) +" :est un voyelle");
            nb_voyelle +=1;
            }else{
            System.out.println( ligne2.charAt(i)+" :est une consonne");
            nb_consomme +=1;    
            }
        }
        System.out.println("le nombre de voyelle est :" +nb_voyelle);
        System.out.println("le nombre de consomme est :" +nb_consomme);

        System.out.println("----le mot le plus long ----" );
        String mot_long="";
        for(int i=0;i<nb_mots;i++){ 
            if(mots[i].length()>mot_long.length()){
                mot_long = mots[i];
            }
        }
        System.out.println("le mot le plus long est :" + mot_long );

    }
}