import java.util.Scanner;

public class StopAndWaitARQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Sender: Sending frame " + i);
            System.out.println("Receiver: ACK " + i + " received");
        }
        System.out.println("All frames sent successfully.");
        sc.close();
    }
}
