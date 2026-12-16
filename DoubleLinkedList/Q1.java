// create a double linked list with 5 nodes and print the values in reverse order
// import java.util.*;
// class Node {
//     int val;
//     Node next, prev;
// }
// public class Q1 {
//     public static void main(String[] args) {
//         Node head = new Node();
//         head.val = 1;
//         Node second = new Node();
//         second.val = 2;
//         Node third = new Node();
//         third.val = 3;
//         Node fourth = new Node();
//         fourth.val = 4;
//         Node fifth = new Node();
//         fifth.val = 5;

//         head.next = second;
//         second.prev = head;
//         second.next = third;
//         third.prev = second;
//         third.next = fourth;
//         fourth.prev = third;
//         fourth.next = fifth;
//         fifth.prev = fourth;

//         // Print values in reverse order
//         Node current = fifth;
//         while (current != null) {
//             System.out.print(current.val + " ");
//             current = current.prev;
//         }
//     }
// }

//  second method
import java.util.*;
// class Node {
//     int val;
//     Node next, prev;
// }
// public class Q1 {
//     public static void main(String[] args) {
//         Node head = null,prev = null;
//         for(int i=1;i<=5;i++){
//             Node newNode = new Node();
//             newNode.val = i;
//             if(head == null){
//                 head = newNode;
//                 newNode.prev = prev;
//             }else{
//                 prev.next = newNode;
//                 newNode.prev = prev;
//             }
//             prev = newNode;
//         }
//         // Print values in reverse order
//         Node current = prev; // Start from the last node
//         while (current != null) {
//             System.out.print(current.val + " ");
//             current = current.prev;
//         }
//     }
// }


// static void printforward(Node head){
//     Node temp = head;
//     while (temp != null) {
//         System.out.print(temp.val + "<-> ");
//         temp = temp.next;
//     }
//     System.out.println("null");
// }
// public static void main(String[] args) {
//     Node head = null, prev = null;
//     for (int i = 1; i <= 5; i++) {
//         Node newNode = new Node();
//         newNode.val = i;
//         if (head == null) {
//             head = newNode;
//             newNode.prev = prev;
//         } else {
//             prev.next = newNode;
//             newNode.prev = prev;
//         }
//         prev = newNode;
//     }
//     // Print values in reverse order
//     Node current = prev; // Start from the last node
//     while (current != null) {
//         System.out.print(current.val + " ");
//         current = current.prev;
//     }
//     System.out.println();
//     printforward(head);
// }
// }

// print a palindrome from a loop
// class solution{
//     public static void main(String[] args) {
//         String str = "racecar";
//         boolean isPalindrome = true;
//         for (int i = 0; i < str.length() / 2; i++) {
//             if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
//                 isPalindrome = false;
//                 break;
//             }
//         }
//         if (isPalindrome) {
//             System.out.println(str + " is a palindrome.");
//         } else {
//             System.out.println(str + " is not a palindrome.");
//         }
//     }
// }


