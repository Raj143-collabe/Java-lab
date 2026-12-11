// q1 create a double linked list with 5 nodes and print the values in reverse order
import java.util.*;
class Node {
    int val;
    Node next, prev;
}
public class Q1 {
    public static void main(String[] args) {
        Node head = new Node();
        head.val = 1;
        Node second = new Node();
        second.val = 2;
        Node third = new Node();
        third.val = 3;
        Node fourth = new Node();
        fourth.val = 4;
        Node fifth = new Node();
        fifth.val = 5;

        head.next = second;
        second.prev = head;
        second.next = third;
        third.prev = second;
        third.next = fourth;
        fourth.prev = third;
        fourth.next = fifth;
        fifth.prev = fourth;

        // Print values in reverse order
        Node current = fifth;
        while (current != null) {
            System.out.print(current.val + " ");
            current = current.prev;
        }
    }
}