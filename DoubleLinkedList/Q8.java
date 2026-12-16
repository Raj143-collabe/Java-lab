//Q8: check if double linked list is palindrome or not
// class Node {
//     int val;
//     Node next, prev;
// }
// public class Q8 {
//     static Node insertAfter(Node head) {
//         return head;
//     }

//     static Node deleteAfter(Node head, int k) {
//         return head;
//     }

//     static boolean checkPalindrome(Node head) {
//         if (head == null) {
//             return true;
//         }

//         Node tail = head;
//         while (tail.next != null) {
//             tail = tail.next;
//         }

//         Node left = head;
//         Node right = tail;
//         while (left != right && left.prev != right) {
//             if (left.val != right.val) {
//                 return false;
//             }
//             left = left.next;
//             right = right.prev;
//         }
//         return true;
//     }
// }

// creating a stack by using a linked list
class Node {
    int val;
    Node next;
}
class Stack {
    Node top;
    void push(int val) {
        Node newNode = new Node();
        newNode.val = val;
        newNode.next = top;
        top = newNode;
    }
    int pop() {
        if (top == null) {
            throw new RuntimeException("Stack is empty");
        }
        int val = top.val;
        top = top.next;
        return val;
    }
    boolean isEmpty() {
        return top == null;
    }
}

