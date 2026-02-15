import java.util.Scanner;

public class Exo1{

    public static void main(String [] args){
        if(args.length < 2){
            System.out.println("nombre argulent insuffisante");
        }

        // integer.parseInt pour convertir un string en entier
        //le nom du programme n'est pas un argument donc 
        // il vas commencer a compter à partir de ce que tu entre comme argument.
        // la soucis comment dire a un argument que si le premier argument a un espace il le laisse 
        // comme ça et le considére comme le premier argument
        //pour convertir en float je met le type de retour .parse(type de retour_aussi)

        String prenom = args[0];
        float somme =0.0f;


        for(int i=1; i < args.length ; i++ ){
            String le_montant = args[i];
            // int montant = Integer.parseInt(le_montant);
            float montant = Float.parseFloat(le_montant);
            System.out.println("la valeur entrer est :" +montant);
            somme +=montant;
        }
        System.out.println(args[0] + " a payer par " + ":" + somme);
        /*String le_montant = args[1];
        int montant = Integer.parseInt(le_montant);
        //Scanner sc = new Scanner(System.in);
        //montant=sc.nextInt();
        System.out.println("la valeur entrer est :" +montant);*/
    }
}