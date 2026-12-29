import java.util.Scanner;

public class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n], rem = new int[n], wt = new int[n], tat = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Burst time P" + (i + 1) + ": ");
            bt[i] = rem[i] = sc.nextInt();
        }
        System.out.print("Enter time quantum: ");
        int q = sc.nextInt();
        if (q <= 0) {
            System.out.println("Time quantum must be positive.");
            return;
        }

        int time = 0, done;
        do {
            done = 1;
            for (int i = 0; i < n; i++) {
                if (rem[i] > 0) {
                    done = 0;
                    int run = Math.min(q, rem[i]);
                    time += run;
                    rem[i] -= run;
                    if (rem[i] == 0) tat[i] = time;
                }
            }
        } while (done == 0);

        double totalWT = 0, totalTAT = 0;
        System.out.println("Process\tBT\tWT\tTAT");
        for (int i = 0; i < n; i++) {
            wt[i] = tat[i] - bt[i];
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
