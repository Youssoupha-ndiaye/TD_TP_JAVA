import java.util.Scanner;


    public class Personne{
        String nom;
        int age;
        
        Personne(String nom , int age){
            this.nom = nom;
            this.age= age;
        }
        public void afficher(){
                System.out.println("nom" + this.nom);
                System.out.println("nom" + this.age);
        }

public class exo2{


        
    public static void main(String [] args){
        // je suis dans le public static donc le je dois faire appele au constructeur 
        // je dois pas l'initialise dans le ()
        Personne P1= new Personne();

        P1.nom="youssoupha";
        P1.age=29;

        P1.afficher();
    }

    }

}