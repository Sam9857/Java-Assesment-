import java.util.Scanner;

public class IdentityMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();
        int[][] m = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = sc.nextInt();
        boolean identity = true;
        for (int i = 0; i < n && identity; i++)
            for (int j = 0; j < n; j++) {
                if (i == j && m[i][j] != 1) { identity = false; break; }
                if (i != j && m[i][j] != 0) { identity = false; break; }
            }
        System.out.println(identity ? "It is an Identity matrix" : "It is not an Identity matrix");
        sc.close();
    }
}
