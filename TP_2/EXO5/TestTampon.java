public class TestTampon {
    public static void main(String[] args) {

        TamponEntiers t = new TamponEntiers(5);

        for (int i = 0; i <= 25; i++) {
            t.ajouter(i);
            System.out.println(t.toString());
        }
        //t.afficher();

        System.out.println("Après vider : " + t.toString());
        t.vider();
        System.out.println("Après vider : " + t.toString());

        System.out.println("=== Test Syracuse 4 ===");
        /*System.out.println t.syracuse(4)*/;
        System.out.println();
        TamponEntiers t1 =t.syracuse(4);
        t1.afficher();
    }
}
