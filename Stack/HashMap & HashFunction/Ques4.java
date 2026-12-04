package Hash;

import java.util.*;

public class Ques4 {

    static class Node {
        int key, value;
        Node next;

        Node(int k, int v) {
            key = k;
            value = v;
        }
    }

    static Node[] table = new Node[10];

    static int hash(int key) {
        return Math.floorMod(key, 10);
    }

    static void put(int key, int value) {
        int i = hash(key);
        Node temp = table[i];

        while (temp != null) {
            if (temp.key == key) {
                temp.value = value;
                return;
            }
            temp = temp.next;
        }

        Node node = new Node(key, value);
        node.next = table[i];
        table[i] = node;
    }

    static Integer get(int key) {
        Node temp = table[hash(key)];

        while (temp != null) {
            if (temp.key == key)
                return temp.value;
            temp = temp.next;
        }

        return null;
    }

    static void remove(int key) {
        int i = hash(key);
        Node temp = table[i], prev = null;

        while (temp != null) {
            if (temp.key == key) {
                if (prev == null)
                    table[i] = temp.next;
                else
                    prev.next = temp.next;
                return;
            }
            prev = temp;
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++)
            put(sc.nextInt(), sc.nextInt());

        int key = sc.nextInt();

        System.out.println(get(key));

        remove(key);

        System.out.println(get(key));
    }
}