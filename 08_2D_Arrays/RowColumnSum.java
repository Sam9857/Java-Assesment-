import java.util.Scanner;

public class RowColumnSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[r][c];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) m[i][j] = sc.nextInt();
        for (int i = 0; i < r; i++) {
            int rowSum = 0;
            for (int j = 0; j < c; j++) rowSum += m[i][j];
            System.out.println("Sum of row " + (i + 1) + " = " + rowSum);
        }
        for (int j = 0; j < c; j++) {
            int colSum = 0;
            for (int i = 0; i < r; i++) colSum += m[i][j];
            System.out.println("Sum of column " + (j + 1) + " = " + colSum);
        }
        sc.close();
    }
}
