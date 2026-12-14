import java.util.Scanner;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int d) {
        data = d;
    }
}

public class Ques1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {

            Node newNode = new Node(sc.nextInt());

            newNode.prev = tail;

            if (tail != null) {
                tail.next = newNode;
            } else {
                head = newNode;
            }

            tail = newNode;
        }

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();

        current = tail;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        sc.close();
    }
}
