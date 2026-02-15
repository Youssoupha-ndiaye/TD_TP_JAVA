public class TamponEntiers {

    private int[] tableau;
    private int index;

    // Constructeur unique prenant la taille initiale
    public TamponEntiers(int taille) {
        tableau = new int[taille];
        index = 0;
    }

    // Méthode qui agrandit le tableau (double la taille)
    public void agrandir() {
        int[] nouveau = new int[tableau.length * 2];
        for (int i = 0; i < tableau.length; i++) {
            nouveau[i] = tableau[i];
        }
        tableau = nouveau;
    }

    // Ajoute un élément à la fin du tampon
    public void ajouter(int e) {
        if (index == tableau.length) {
            agrandir();
        }
        tableau[index] = e;
        index++;
    }

    public void vider() {
        index = 0;
    }

    public int element(int i) {
        return tableau[i];
    }

    public int nbElements() {
        return index;
    }

    public String toString() {
        if (index == 0) return "[]";

        String s = "[";
        for (int i = 0; i < index; i++) {
            s += tableau[i];
            if (i < index - 1) 
            s += ",";
        }
        s += "]";
        return s;
    }

    public void afficher() {
        for (int i = 0; i < index; i++) {
            System.out.println(tableau[i]);
        }
    }

            public static TamponEntiers syracuse(int n) {
            TamponEntiers t = new TamponEntiers(10);

            while (n != 1) {
                t.ajouter(n);
                if (n % 2 == 0)
                    n = n / 2;
                else
                    n = 3 * n + 1;
            }

            t.ajouter(1);
            return t;
        }
}
