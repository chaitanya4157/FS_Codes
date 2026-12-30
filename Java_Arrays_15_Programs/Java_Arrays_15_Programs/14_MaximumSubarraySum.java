import java.util.Scanner;

public class MaximumSubarraySum {
    // Kadane's algorithm: finds the maximum sum of a contiguous subarray.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println("Array must not be empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long currentSum = arr[0];
        long maxSum = arr[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Maximum subarray sum = " + maxSum);
        sc.close();
    }
}
