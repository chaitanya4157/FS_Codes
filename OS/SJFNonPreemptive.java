import java.util.Scanner;

public class SJFNonPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n], p = new int[n], wt = new int[n], tat = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = i + 1;
            System.out.print("Burst time P" + p[i] + ": ");
            bt[i] = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++)
            for (int j = i + 1; j < n; j++)
                if (bt[i] > bt[j]) {
                    int t = bt[i]; bt[i] = bt[j]; bt[j] = t;
                    t = p[i]; p[i] = p[j]; p[j] = t;
                }

        for (int i = 1; i < n; i++) wt[i] = wt[i - 1] + bt[i - 1];
        System.out.println("Process\tBT\tWT\tTAT");
        for (int i = 0; i < n; i++) {
            tat[i] = wt[i] + bt[i];
            System.out.println("P" + p[i] + "\t" + bt[i] + "\t" +
                    wt[i] + "\t" + tat[i]);
        }
        sc.close();
    }
}
