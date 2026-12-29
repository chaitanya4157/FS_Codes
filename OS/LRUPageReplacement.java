import java.util.*;

public class LRUPageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();
        int[] pages = new int[n];
        for (int i = 0; i < n; i++) pages[i] = sc.nextInt();

        System.out.print("Enter number of frames: ");
        int f = sc.nextInt();
        LinkedHashSet<Integer> frames = new LinkedHashSet<>();
        int faults = 0;

        for (int page : pages) {
            if (!frames.contains(page)) {
                faults++;
                if (frames.size() == f && f > 0) {
                    Iterator<Integer> it = frames.iterator();
                    it.next();
                    it.remove();
                }
            } else {
                frames.remove(page);
            }
            if (f > 0) frames.add(page);
            System.out.println("Page " + page + " -> " + frames);
        }
        System.out.println("Page faults = " + faults);
        sc.close();
    }
}
