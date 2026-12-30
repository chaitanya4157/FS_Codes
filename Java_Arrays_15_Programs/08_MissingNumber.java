import java.util.Scanner;

public class MissingNumber {
    // Assumes the array contains distinct numbers from 1 to n, with one missing.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n (numbers are from 1 to n): ");
        int n = sc.nextInt();
        int[] arr = new int[n - 1];

        System.out.println("Enter " + (n - 1) + " numbers:");
        long actualSum = 0;
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
            actualSum += arr[i];
        }

        long expectedSum = (long) n * (n + 1) / 2;
        System.out.println("Missing number = " + (expectedSum - actualSum));
        sc.close();
    }
}
