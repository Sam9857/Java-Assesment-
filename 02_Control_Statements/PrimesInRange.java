public class PrimesInRange {
    public static void main(String[] args) {
        System.out.println("Prime numbers between 1 and 100:");
        for (int n = 2; n <= 100; n++) {
            boolean prime = true;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) { prime = false; break; }
            }
            if (prime) System.out.print(n + " ");
        }
        System.out.println();
    }
}
