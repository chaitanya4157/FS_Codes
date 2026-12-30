import java.util.Scanner;

public class MajorityElement {
    // A majority element appears more than n/2 times.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int candidate = 0;
        int count = 0;
        for (int value : arr) {
            if (count == 0) {
                candidate = value;
                count = 1;
            } else if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int value : arr) {
            if (value == candidate) {
                count++;
            }
        }

        if (count > n / 2) {
            System.out.println("Majority element = " + candidate);
        } else {
            System.out.println("No majority element found.");
        }
        sc.close();
    }
}
