import java.util.Scanner;

public class BankersAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter processes and resource types: ");
        int n = sc.nextInt(), m = sc.nextInt();
        int[][] alloc = new int[n][m], max = new int[n][m], need = new int[n][m];
        int[] avail = new int[m], work = new int[m];
        boolean[] finish = new boolean[n];

        System.out.println("Enter allocation matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++) alloc[i][j] = sc.nextInt();

        System.out.println("Enter maximum matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++) max[i][j] = sc.nextInt();

        System.out.println("Enter available resources:");
        for (int j = 0; j < m; j++) {
            avail[j] = sc.nextInt();
            work[j] = avail[j];
        }

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                need[i][j] = max[i][j] - alloc[i][j];

        int count = 0;
        StringBuilder sequence = new StringBuilder();
        while (count < n) {
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (!finish[i]) {
                    int j;
                    for (j = 0; j < m; j++)
                        if (need[i][j] > work[j]) break;
                    if (j == m) {
                        for (j = 0; j < m; j++) work[j] += alloc[i][j];
                        finish[i] = true;
                        count++;
                        sequence.append("P").append(i).append(" ");
                        found = true;
                    }
                }
            }
            if (!found) break;
        }

        if (count == n) System.out.println("Safe sequence: " + sequence);
        else System.out.println("System is not in a safe state.");
        sc.close();
    }
}
