import java.util.Scanner;

public class DiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();
        int[][] m = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < n; i++) sum += m[i][i];
        System.out.println("Sum of main diagonal = " + sum);
        sc.close();
    }
}
