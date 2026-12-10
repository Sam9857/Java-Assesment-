import java.util.Scanner;

public class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements (at least 2): ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int x : arr) {
            if (x < first) { second = first; first = x; }
            else if (x < second && x != first) second = x;
        }
        if (second == Integer.MAX_VALUE) System.out.println("No second smallest element");
        else System.out.println("Second smallest = " + second);
        sc.close();
    }
}
