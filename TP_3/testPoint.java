public class testPoint{
    public static void main(String [] args){
        Point p= new Point(2,3);
        PointColor pc = new PointColor (10, 5, "jaune");
        p.afficher();
        pc.afficherColor();
        String couleur = pc.getCouleur();
        System.out.println("coleur" +couleur);

       // ((PointColor) p).getCouleur();
       //il affiche une erreur de caste entre les deux classes
       //((Point) pc).afficher();//il affiche juste le point (x,y) mm si c un pointColor.

     // System.out.println(p) ;//on dirait qu'il affiche un pointeur (ou reference de l'objet point).
     // System.out.println(pc); //on dirait qu'il affiche un pointeur (ou reference de l'objet pointColor).

      boolean res = (new Point(10, 10)).equals(new Point(10, 10)); // il compare les refences(pointeurs) entre les deuxs points
      System.out.println(res);

      boolean resultat = (new PointColor(10, 10,"jaune")).equal(new PointColor(10, 10,"jaune")); // il compare les refences(pointeurs) entre les deuxs points
      System.out.println(resultat);

    }
}