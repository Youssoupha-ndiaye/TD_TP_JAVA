public class syracuse {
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
