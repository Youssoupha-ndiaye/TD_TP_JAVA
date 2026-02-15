import java.util.Arrays;

public class EntOrd {
    private int[] elements;
    private int tailleMax;
    private int nbElements;

    public EntOrd(int tailleMax) {
        this.tailleMax = tailleMax;
        this.elements = new int[tailleMax];
        this.nbElements = 0;
    }

    public void insertion(int x) {
        if (nbElements >= tailleMax) {
            System.out.println("Ensemble plein !");
            return;
        }
        if (appartient(x)) return;

        int i = nbElements - 1;
        while (i >= 0 && elements[i] > x) {
            elements[i + 1] = elements[i];
            i--;
        }
        elements[i + 1] = x;
        nbElements++;
    }

    public void suppression(int x) {
        int pos = -1;
        for (int i = 0; i < nbElements; i++) {
            if (elements[i] == x) {
                pos = i;
                break;
            }
        }
        if (pos == -1) return; 

        for (int i = pos; i < nbElements - 1; i++) {
            elements[i] = elements[i + 1];
        }
        nbElements--;
    }

    public boolean appartient(int x) {
        for (int i = 0; i < nbElements; i++) {
            if (elements[i] == x) return true;
        }
        return false;
    }

    public int succ(int x) {
        for (int i = 0; i < nbElements - 1; i++) {
            if (elements[i] == x)
                return elements[i + 1];
        }
        System.out.println("Absence de successeur pour : " + x);
        return -1;
    }

    public int pred(int x) {
        for (int i = 1; i < nbElements; i++) {
            if (elements[i] == x)
                return elements[i - 1];
        }
        System.out.println("Absence de predecesseur pour : " + x);
        return -1;
    }

    public EntOrd union(EntOrd e1) {
        EntOrd resultat = new EntOrd(this.tailleMax + e1.tailleMax);
        for (int i = 0; i < this.nbElements; i++) resultat.insertion(this.elements[i]);
        for (int i = 0; i < e1.nbElements; i++) resultat.insertion(e1.elements[i]);
        return resultat;
    }

    public EntOrd inter(EntOrd e1) {
        EntOrd resultat = new EntOrd(Math.min(this.tailleMax, e1.tailleMax));
        for (int i = 0; i < this.nbElements; i++) {
            if (e1.appartient(this.elements[i]))
                resultat.insertion(this.elements[i]);
        }
        return resultat;
    }

    public void afficher() {
        System.out.print("{ ");
        for (int i = 0; i < nbElements; i++) {
            System.out.print(elements[i] + " ");
        }
        System.out.println("}");
    }
}
