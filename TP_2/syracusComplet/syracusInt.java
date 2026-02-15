public class syracusInt {

    // ------------------------------
    //  CLASSE TAMPONENTIERS
    // ------------------------------
    public static class TamponEntiers {

        private int[] tableau;
        private int index;

        // Constructeur unique
        public TamponEntiers(int taille) {
            tableau = new int[taille];
            index = 0;
        }

        // Double la taille du tableau
        public void agrandir() {
            int[] nouveau = new int[tableau.length * 2];
            for (int i = 0; i < tableau.length; i++) {
                nouveau[i] = tableau[i];
            }
            tableau = nouveau;
        }

        // Ajoute un élément
        public void ajouter(int e) {
            if (index == tableau.length) {
                agrandir();
            }
            tableau[index] = e;
            index++;
        }

        // Vide le tampon
        public void vider() {
            index = 0;
        }

        // Donne l’élément d’indice i
        public int element(int i) {
            return tableau[i];
        }

        // Nombre d’éléments stockés
        public int nbElements() {
            return index;
        }

        // Affiche les éléments un par un
        public void afficher() {
            for (int i = 0; i < index; i++) {
                System.out.println(tableau[i]);
            }
        }

        // toString() → format [1,2,3]
        public String toString() {
            if (index == 0) return "[]";

            String s = "[";
            for (int i = 0; i < index; i++) {
                s += tableau[i];
                if (i < index - 1) s += ",";
            }
            s += "]";
            return s;
        }
    }

    // ------------------------------
    //  METHODE DE SYRACUSE
    // ------------------------------
    public static TamponEntiers syracuse(int n) {
        TamponEntiers t = new TamponEntiers(10);

        while (n != 1) {
            t.ajouter(n);

            if (n % 2 == 0)
                n = n / 2;
            else
                n = 3 * n + 1;
        }

        t.ajouter(1); // dernier élément
        return t;
    }

    // ------------------------------
    //  METHODE syracuse(String)
    //  avec Integer.parseInt()
    // ------------------------------
    public static TamponEntiers syracuse(String s) {
        int n = Integer.parseInt(s);
        return syracuse(n);
    }

    // ------------------------------
    //  MAIN PRINCIPAL
    // ------------------------------
    public static void main(String[] args) {

        System.out.println("=== Test Syracuse 4 ===");
        System.out.println(syracuse(4).toString());
        System.out.println();

        System.out.println("=== Test Syracuse 5 ===");
        System.out.println(syracuse(5).toString());
        System.out.println();

        System.out.println("=== Test Syracuse 27 ===");
        System.out.println(syracuse(27).toString());
        System.out.println();

        System.out.println("=== Test Syracuse 29 ===");
        System.out.println(syracuse(29).toString());
        System.out.println();

        // Test avec String
        System.out.println("=== Test Syracuse (String) \"12\" ===");
        System.out.println(syracuse("12").toString());
    }
}
