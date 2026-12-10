import java.util.Scanner;

public class SmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int min = arr[0];
        for (int x : arr) if (x < min) min = x;
        System.out.println("Smallest element = " + min);
        sc.close();
    }
}
