public class Point {
    private int x;
    private int y;
    public Point (int abs, int ord){
        this.x=abs;
        this.y=ord;
     }

    public void afficher (){
    System.out.println("Point[" + x + ", " + y + "]");
    }


// la redéfinition de la méthode equals
/*    public boolean equals(Point p1){
        if((this.x==p1.x) && (this.y==p1.y)){
                return true;
        }
        else {
            return false;
        }
    }

}
*/
}