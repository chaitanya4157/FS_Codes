import java.util.Scanner;

public class FCFSScheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n], wt = new int[n], tat = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Burst time P" + (i + 1) + ": ");
            bt[i] = sc.nextInt();
        }
        for (int i = 1; i < n; i++) wt[i] = wt[i - 1] + bt[i - 1];

        double totalWT = 0, totalTAT = 0;
        System.out.println("Process\tBT\tWT\tTAT");
        for (int i = 0; i < n; i++) {
            tat[i] = wt[i] + bt[i];
            totalWT += wt[i];
            totalTAT += tat[i];
            System.out.println("P" + (i + 1) + "\t" + bt[i] + "\t" +
                    wt[i] + "\t" + tat[i]);
        }
        System.out.printf("Average WT = %.2f%n", totalWT / n);
        System.out.printf("Average TAT = %.2f%n", totalTAT / n);
        sc.close();
    }
}
