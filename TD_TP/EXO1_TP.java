import java.util.Scanner;
import javax.swing.JOptionPane;

public class EXO1_TP{
    public static void main(String [] args){

        // la premiere partie
        /*String nom;
        int age;
        float taille;
        Scanner sc =new Scanner(System.in);
        System.out.println("entrer le nom du personne");
        nom=sc.nextLine();
        System.out.println("le nom du personne est " + nom);
        System.out.println("entrer lage du personne");
        age=sc.nextInt();
        System.out.println("age du personne est :" +age);
        System.out.println("entrer la taille du personne");
        taille=sc.nextFloat();
        System.out.println("la taille du personne est :" +taille);*/

        //la deuxieme partie
        String s;
        s=JOptionPane.showInputDialog("entrer une chaine");
        System.out.print("afficher s" +s);
        // la question numereo 3
        int val=40;
        System.out.printf("la valeur lue est %d\n",val);
        System.out.printf("le %2$s %1$s %3$s", "java","langage" , "est tres cool");
        // ici ça permet de positionner les element à ecrire suivant un ordre

        //faire des recherches sur java.util.Formatter et 
        //System.out.format();
    }
}

/*import java.util.Formatter;
        Formatter fmt = new Formatter();
        fmt.format("Nom : %s, Âge : %d ans", "Youssoupha", 22);
        System.out.println(fmt);  // affiche : Nom : Youssoupha, Âge : 22 ans
        fmt.close();*/