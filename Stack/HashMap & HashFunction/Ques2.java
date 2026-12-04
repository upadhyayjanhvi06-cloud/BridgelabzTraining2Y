package Hash;

import java.util.*;

public class Ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int target = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int x : a) {
            if (set.contains(target - x)) {
                found = true;
                break;
            }
            set.add(x);
        }

        System.out.println(found ? "Pair Found" : "Pair Not Found");
    }
}