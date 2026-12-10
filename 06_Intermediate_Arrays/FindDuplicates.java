import java.util.Scanner;

public class FindDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        boolean[] printed = new boolean[n];
        System.out.print("Duplicate elements: ");
        boolean any = false;
        for (int i = 0; i < n; i++) {
            if (printed[i]) continue;
            int count = 1;
            for (int j = i + 1; j < n; j++)
                if (arr[i] == arr[j]) { count++; printed[j] = true; }
            if (count > 1) { System.out.print(arr[i] + " "); any = true; }
        }
        if (!any) System.out.print("None");
        System.out.println();
        sc.close();
    }
}
