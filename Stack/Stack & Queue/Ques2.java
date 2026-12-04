import java.util.*;

public class Ques2 {

    static void insert(Stack<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) {
            s.push(x);
            return;
        }

        int a = s.pop();
        insert(s, x);
        s.push(a);
    }

    static void sort(Stack<Integer> s) {
        if (s.isEmpty()) return;

        int x = s.pop();
        sort(s);
        insert(s, x);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> s = new Stack<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++)
            s.push(sc.nextInt());

        sort(s);

        System.out.println(s);
    }
}