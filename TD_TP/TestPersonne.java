public class TestPersonne {
    public static void main(String[] args) {
        double[] comptes = {1000.0, 2000.0, 3000.0};

        Personne p1 = new Personne("Kane", 25, comptes);

        System.out.println("Avant division :");
        p1.afficher();

        p1.diviserParDeux();

        System.out.println("\nAprès division :");
        p1.afficher();

        Personne p2 = new Personne("Kane", 25, comptes);

        System.out.println("\nDeuxième objet :");
        p2.afficher();

    }
}