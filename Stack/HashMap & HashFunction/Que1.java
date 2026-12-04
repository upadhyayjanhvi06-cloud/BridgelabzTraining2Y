package Hash;

import java.util.*;

public class Que1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        map.put(0, new ArrayList<>(Arrays.asList(-1)));

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += a[i];

            if (map.containsKey(sum)) {
                for (int j : map.get(sum)) {
                    for (int k = j + 1; k <= i; k++)
                        System.out.print(a[k] + " ");
                    System.out.println();
                }
            }

            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }
    }
}