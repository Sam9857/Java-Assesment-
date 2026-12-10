import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (numbers range from 1 to n): ");
        int n = sc.nextInt();
        System.out.println("Enter " + (n - 1) + " numbers:");
        int sum = 0;
        for (int i = 0; i < n - 1; i++) sum += sc.nextInt();
        int expected = n * (n + 1) / 2;
        System.out.println("Missing number = " + (expected - sum));
        sc.close();
    }
}
