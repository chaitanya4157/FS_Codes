import java.util.Arrays;
import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int index = 0;
        for (int value : arr) {
            if (value != 0) {
                arr[index++] = value;
            }
        }
        while (index < n) {
            arr[index++] = 0;
        }

        System.out.println("Array after moving zeros = " + Arrays.toString(arr));
        sc.close();
    }
}
