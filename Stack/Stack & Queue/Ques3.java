import java.util.*;

public class Ques3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int[] span = new int[n];

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && a[s.peek()] <= a[i])
                s.pop();

            span[i] = s.isEmpty() ? i + 1 : i - s.peek();
            s.push(i);
        }

        for (int x : span)
            System.out.print(x + " ");
    }
}