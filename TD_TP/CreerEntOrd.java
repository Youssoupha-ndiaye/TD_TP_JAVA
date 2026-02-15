public class CreerEntOrd {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage : entrer des chiffres sur la ligne de commande");
            return;
        }

        EntOrd e1 = new EntOrd(50);

        for(int i=0; i < args.length ; i++ ) {
            int val = Integer.parseInt(args[i]);
            e1.insertion(val);
        }

        System.out.println("Ensemble créé à partir des arguments : ");
        e1.afficher();

        int j = e1.succ(6);
        System.out.println("le successeur est :" + j);

        EntOrd e2 = new EntOrd(50);
        e2.insertion(3);
        e2.insertion(6);
        e2.insertion(9);

        System.out.print("Deuxième ensemble : ");
        e2.afficher();

        EntOrd union = e1.union(e2);
        System.out.print("Union : ");
        union.afficher();

        int k = e1.pred(5);
        System.out.println("le predecesseur est :" + k);

        EntOrd inter = e1.inter(e2);
        System.out.print("Intersection : ");
        inter.afficher();
        System.out.print("la suppression de x : ");
        inter.suppression(6);
        inter.afficher();

    }
}