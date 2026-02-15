import java.util.Scanner;


//faire le tri dans un tableau

public class exo2{
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("entrer la taille du tableau");
        n= sc.nextInt();
        int[] tab = new int[n];
        System.out.println("entrer les elements du tableau");
        for(int i=0;i<n;i++){
            tab[i]= sc.nextInt();
        }
        //tri a bulle
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(tab[j]>tab[j+1]){
                    //echanger
                    int temp = tab[j];
                    tab[j]= tab[j+1];
                    tab[j+1]= temp;
                }
            }
        }

    }
}