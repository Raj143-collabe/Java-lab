//  insert a node at the beginning of the double linked list
import java.util.*;
class Node {
    int val;
    Node next, prev;
}
public class Q2 {
    public static void main(String[] args) {
        Node head = new Node();
        head.val = 1;
        Node second = new Node();
        second.val = 2;
        Node third = new Node();
        third.val = 3;
        head.next = second;
        second.prev = head;
        second.next = third;
        third.prev = second;
        third.next = null;
        Node newNode = new Node();
        newNode.val = 0;
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        // Print values in reverse order
        Node current = head;
        while (current != null) {
            System.out.print(current.val + " ");
            current = current.next;
        }
    }
}
