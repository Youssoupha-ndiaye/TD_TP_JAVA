public class PointColor extends Point{
        private String couleur;

        public PointColor(int abs, int ord,String color){
            super(abs,ord);
            couleur=color;
        }
        public String getCouleur (){
            return couleur ;
        }
        public void afficherColor (){
            afficher();
            System.out.println(" la couleur est :" + this.couleur);
        }

        public boolean equal(PointColor p1){
            if(equals(p1) &&(this.couleur==p1.couleur)){
                    return true;
            }
            else {
                return false;
            }
        }
}
