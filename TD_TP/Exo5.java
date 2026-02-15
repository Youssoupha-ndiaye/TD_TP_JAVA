/*class MaClasse{ 
    static int a = 0; 
    MaClasse (){
         a = a + 1; 
    }
public static void main(String[] uneChaine){
        MaClasse c1 = new MaClasse (); MaClasse c2 = new MaClasse();
        System.out.println("MaClasse: " + a); 
}
}
*/
class Test{
int i; 
Test(int i) { 
    this.i = i; i = 15; 
    }
void i() {Test i = new Test(3); System.out.println(i.i);
 //i.i();
  }
public static void main(String[] uneChaine) { 
    //System.out.println("monsieur");
    Test i = new Test(34); 
    i.i();
    }
 }