import java.util.Scanner;

public class PriorityScheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n], pr = new int[n], p = new int[n], wt = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = i + 1;
            System.out.print("Burst time and priority for P" + p[i] + ": ");
            bt[i] = sc.nextInt();
            pr[i] = sc.nextInt();
        }
        // Smaller priority number means higher priority.
        for (int i = 0; i < n - 1; i++)
            for (int j = i + 1; j < n; j++)
                if (pr[i] > pr[j]) {
                    int t = pr[i]; pr[i] = pr[j]; pr[j] = t;
                    t = bt[i]; bt[i] = bt[j]; bt[j] = t;
                    t = p[i]; p[i] = p[j]; p[j] = t;
                }

        for (int i = 1; i < n; i++) wt[i] = wt[i - 1] + bt[i - 1];
        System.out.println("Process\tBT\tPriority\tWT\tTAT");
        for (int i = 0; i < n; i++)
            System.out.println("P" + p[i] + "\t" + bt[i] + "\t" +
                    pr[i] + "\t\t" + wt[i] + "\t" + (wt[i] + bt[i]));
        sc.close();
    }
}
