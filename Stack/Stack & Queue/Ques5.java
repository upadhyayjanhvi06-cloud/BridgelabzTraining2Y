import java.util.*;

public class Ques5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] petrol = new int[n];
        int[] distance = new int[n];

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }

        int start = 0, balance = 0, total = 0;

        for (int i = 0; i < n; i++) {
            balance += petrol[i] - distance[i];
            total += petrol[i] - distance[i];

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }

        System.out.println(total >= 0 ? start : -1);
    }
}