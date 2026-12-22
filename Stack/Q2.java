/*Reverse a String Using a Stack*/
package Stack;

public class Q2 {
    public String reverseString(String s) {
        char[] st = new char[s.length()];
        int top = -1;

        for (char c : s.toCharArray()) {
            st[++top] = c;
        }

        StringBuilder reversed = new StringBuilder();
        while (top >= 0) {
            reversed.append(st[top--]);
        }

        return reversed.toString();
    }
}                                                                
