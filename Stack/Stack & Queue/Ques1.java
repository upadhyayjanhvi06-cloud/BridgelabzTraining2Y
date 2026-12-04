
import java.util.*;

public class Ques1 {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    void enqueue(int x) {
        s1.push(x);
    }

    int dequeue() {
        if (s2.isEmpty())
            while (!s1.isEmpty())
                s2.push(s1.pop());

        return s2.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ques1 q = new Ques1();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++)
            q.enqueue(sc.nextInt());

        while (!q.s1.isEmpty() || !q.s2.isEmpty())
            System.out.print(q.dequeue() + " ");
    }
}