import java.util.*;

public class FIFOPageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();
        int[] pages = new int[n];
        for (int i = 0; i < n; i++) pages[i] = sc.nextInt();

        System.out.print("Enter number of frames: ");
        int f = sc.nextInt();
        Queue<Integer> frames = new LinkedList<>();
        int faults = 0;

        for (int page : pages) {
            if (!frames.contains(page)) {
                faults++;
                if (frames.size() == f) frames.poll();
                if (f > 0) frames.add(page);
            }
            System.out.println("Page " + page + " -> " + frames);
        }
        System.out.println("Page faults = " + faults);
        sc.close();
    }
}
