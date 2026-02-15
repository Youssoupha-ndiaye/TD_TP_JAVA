import java.util.Scanner;

public class EXO4{
    public static void main(String args[]){
        float y=0.0f;float w=0.0f;float a=0.0f; float b=0.0f;double c=0.0f;
        int x;
        System.out.println("entrer un nombre reel");
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();
        System.out.println("vous avez entre le nombre : " +x);
        if(1-Math.exp(x) == 0.00000){
            System.out.println("Expression 1 : Expression indefinie");
        }else{
            y = (float)(x/(1-Math.exp(x)));
            System.out.println("Expression 1 :" +y);
        }

        if(x < 0 && x-1 == 0){
            System.out.println("Expression 2 : Expression indefinie");
        }else{
            double z= x * Math.log(x) * Math.exp(2/(x-1));
            // z = (float)(x*Math.log(x)*Math.exp(2/(x-1)));
            System.out.println("Expression 2 :" +z);
        }      

        if(2-x == 0.00000){
            System.out.println("Expression 3 : Expression indefinie");
        }else{
            w = (float)((-x-Math.sqrt(Math.pow(x,2)-8*x))/(2 - x));
            System.out.println("Expression 3 :" +w);
        }
        

        if(x == 0){
            System.out.println("Expression 4 : Expression indefinie");
        }else if((Math.pow(x,2) - 1/x) < 0){
             System.out.println("Expression 4 : Expression indefinie");
        }else {
            c=Math.log(Math.sqrt(Math.pow(x,2) - (1/x)));
            b=(float)(Math.sqrt((Math.sin(x)-(x/20))*c));
            System.out.println("Expression 4 :" +b);
        }

    }
}