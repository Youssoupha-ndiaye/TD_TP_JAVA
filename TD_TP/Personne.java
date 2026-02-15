public class Personne {
    private String nom;
    private int age;
    private double[] comptes;

    public Personne(String nom, int age, double[] comptes) {
        this.nom = nom;
        this.age = age;
        this.comptes = comptes;
    }

    public void afficher() {
        System.out.println("Nom : " + nom);
        System.out.println("Age : " + age + " ans");
        if (comptes != null) {
            System.out.print("Comptes : ");
            for (int i = 0; i < comptes.length; i++) {
                System.out.print(comptes[i] + "  ");
            }
            System.out.println();
        }
    }

    public void diviserParDeux() {
        if (comptes != null) {
            for (int i = 0; i < comptes.length; i++) {
                comptes[i] /= 2;
            }
        }
    }
}