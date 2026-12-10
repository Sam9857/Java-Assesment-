import java.util.Scanner;

public class CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] src = new int[n];
        for (int i = 0; i < n; i++) src[i] = sc.nextInt();
        int[] dest = new int[n];
        for (int i = 0; i < n; i++) dest[i] = src[i];
        System.out.print("Copied array: ");
        for (int x : dest) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}
