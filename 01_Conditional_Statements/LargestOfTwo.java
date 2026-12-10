import java.util.Scanner;

public class LargestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        if (a > b) System.out.println("Larger number: " + a);
        else if (b > a) System.out.println("Larger number: " + b);
        else System.out.println("Both numbers are equal");
        sc.close();
    }
}
