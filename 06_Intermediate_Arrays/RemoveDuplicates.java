import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int[] result = new int[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            boolean dup = false;
            for (int j = 0; j < size; j++)
                if (result[j] == arr[i]) { dup = true; break; }
            if (!dup) result[size++] = arr[i];
        }
        System.out.print("Array without duplicates: ");
        for (int i = 0; i < size; i++) System.out.print(result[i] + " ");
        System.out.println();
        sc.close();
    }
}
