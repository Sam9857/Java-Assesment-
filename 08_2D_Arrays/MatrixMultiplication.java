import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns of first matrix: ");
        int r1 = sc.nextInt(), c1 = sc.nextInt();
        System.out.print("Enter rows and columns of second matrix: ");
        int r2 = sc.nextInt(), c2 = sc.nextInt();
        if (c1 != r2) {
            System.out.println("Multiplication not possible: columns of A must equal rows of B");
            sc.close();
            return;
        }
        int[][] a = new int[r1][c1], b = new int[r2][c2], prod = new int[r1][c2];
        System.out.println("Enter first matrix:");
        for (int i = 0; i < r1; i++) for (int j = 0; j < c1; j++) a[i][j] = sc.nextInt();
        System.out.println("Enter second matrix:");
        for (int i = 0; i < r2; i++) for (int j = 0; j < c2; j++) b[i][j] = sc.nextInt();
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c2; j++)
                for (int k = 0; k < c1; k++)
                    prod[i][j] += a[i][k] * b[k][j];
        System.out.println("Product matrix:");
        for (int[] row : prod) {
            for (int x : row) System.out.print(x + "\t");
            System.out.println();
        }
        sc.close();
    }
}
