package Hash;

import java.util.*;

public class Ques3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            set.add(a[i]);
        }

        int longest = 0;

        for (int x : set) {
            if (!set.contains(x - 1)) {
                int count = 1;
                int num = x;

                while (set.contains(num + 1)) {
                    num++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        System.out.println(longest);
    }
}