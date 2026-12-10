import java.util.Scanner;

public class SeparateEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Even elements first: ");
        for (int x : arr) if (x % 2 == 0) System.out.print(x + " ");
        for (int x : arr) if (x % 2 != 0) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}
