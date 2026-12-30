import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSum {
    // Prints the indices of two elements whose sum equals the target.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int needed = target - arr[i];
            if (seen.containsKey(needed)) {
                System.out.println("Indices = " + seen.get(needed) + ", " + i);
                System.out.println("Values = " + needed + ", " + arr[i]);
                sc.close();
                return;
            }
            seen.put(arr[i], i);
        }

        System.out.println("No pair found.");
        sc.close();
    }
}
