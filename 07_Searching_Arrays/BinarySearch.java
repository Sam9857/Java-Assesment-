import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements in ascending order:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        int low = 0, high = n - 1, index = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == key) { index = mid; break; }
            else if (arr[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        System.out.println(index != -1 ? "Found at index " + index : "Element not found");
        sc.close();
    }
}
