import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n < 2) {
            System.out.println("At least two elements are required.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int value : arr) {
            if (largest == null || value > largest) {
                if (largest == null || value != largest) {
                    secondLargest = largest;
                }
                largest = value;
            } else if (value != largest &&
                       (secondLargest == null || value > secondLargest)) {
                secondLargest = value;
            }
        }

        if (secondLargest == null) {
            System.out.println("No distinct second-largest element.");
        } else {
            System.out.println("Second-largest element = " + secondLargest);
        }
        sc.close();
    }
}
