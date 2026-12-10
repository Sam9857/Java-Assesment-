import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        // Maximum of arr[j] - arr[i] where j > i
        int maxDiff = arr[1] - arr[0];
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (arr[j] - arr[i] > maxDiff) maxDiff = arr[j] - arr[i];
        System.out.println("Maximum difference = " + maxDiff);
        sc.close();
    }
}
