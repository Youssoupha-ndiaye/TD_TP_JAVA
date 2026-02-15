public class exo1{
    public static void main(String [] args){
        int i =55;
        int nb_chiffre=0;
        int somme_chiffre=0;
        int inverse_int=0;
        while(i%10 != 0){
            nb_chiffre +=1;
            somme_chiffre += i%10; 
            inverse_int = inverse_int*10 + i%10;
            i = i/10;
        }

        System.out.println("le nombre de chiffre est :" + nb_chiffre);
        System.out.println("la somme des chiffres est :" + somme_chiffre);
        System.out.println("le nombre inverse est :" + inverse_int);
        int last_numb= inverse_int;
        int first_numb=i;
        System.out.println(last_numb);


        if(last_numb==first_numb){
            System.out.println("cest un palindrome");
        }
            System.out.println("it s not a palindrome");
        
    }

}