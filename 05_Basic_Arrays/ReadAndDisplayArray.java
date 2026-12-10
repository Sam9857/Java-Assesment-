import java.util.Scanner;

public class ReadAndDisplayArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Array elements: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}
