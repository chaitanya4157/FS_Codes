import java.util.Scanner;

public class DistanceVectorRouting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of routers: ");
        int n = sc.nextInt();
        int[][] cost = new int[n][n];

        System.out.println("Enter cost matrix (use 999 for no direct link):");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                cost[i][j] = sc.nextInt();

        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (cost[i][k] + cost[k][j] < cost[i][j])
                        cost[i][j] = cost[i][k] + cost[k][j];

        System.out.println("Shortest distance table:");
        for (int[] row : cost) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
        sc.close();
    }
}
