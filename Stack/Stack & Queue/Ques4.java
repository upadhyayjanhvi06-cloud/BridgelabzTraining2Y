import java.util.*;

public class Ques4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int k = sc.nextInt();

        if (k < 1 || k > n) return;

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            while (!dq.isEmpty() && dq.peekFirst() <= i - k)
                dq.pollFirst();

            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i])
                dq.pollLast();

            dq.addLast(i);

            if (i >= k - 1)
                System.out.print(a[dq.peekFirst()] + " ");
        }
    }
}