import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter number to search: ");
        int key = sc.nextInt();
        boolean found = false;
        for (int x : arr) if (x == key) { found = true; break; }
        System.out.println(found ? key + " exists in the array" : key + " does not exist in the array");
        sc.close();
    }
}
