import java.util.Scanner;

public class EXO2{
    public static void  main(String [] args){
        if(args.length < 1){
            System.out.println("nombre argulent insuffisante");
            return ;
        }
        String mot=args[0];
        String chainePaire="";
        String chaineImpaire="";
        int i;
        for(i=0 ; i < mot.length() ; i++){
            if(i%2 == 0){//paire
                chainePaire+=mot.charAt(i);
            }
            else{
                chaineImpaire +=mot.charAt(i);
            }
        }
        System.out.println("les caractére dindice impaire sont :" + chaineImpaire );
        System.out.println("les caractére dindice paire sont :" + chainePaire );

    }
}