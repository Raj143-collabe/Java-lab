// reverse a double linked list
class Node {
    int val;
    Node next, prev;
}
public class Q5 {
    static Node reverseList(Node head) {
        Node current = head;
        Node prev = null;
        Node next = null;

        while (current != null) {
            next = current.next; // Store the next node
            current.next = prev; // Reverse the next pointer
            current.prev = next; // Reverse the prev pointer
            prev = current;      // Move prev to current
            current = next;      // Move to the next node
        }
        return prev; // New head of the reversed list
    }
}
