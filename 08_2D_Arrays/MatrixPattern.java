public class MatrixPattern {
    public static void main(String[] args) {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Matrix:");
        for (int[] row : m) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
        System.out.print("Diagonal elements: ");
        for (int i = 0; i < m.length; i++) System.out.print(m[i][i] + " ");
        System.out.println();
    }
}
