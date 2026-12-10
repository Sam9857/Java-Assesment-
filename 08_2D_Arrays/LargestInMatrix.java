import java.util.Scanner;

public class LargestInMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[r][c];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) m[i][j] = sc.nextInt();
        int max = m[0][0];
        for (int[] row : m) for (int x : row) if (x > max) max = x;
        System.out.println("Largest element = " + max);
        sc.close();
    }
}
