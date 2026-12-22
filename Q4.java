// Remove All Adjacent Duplicates in a Strig

public class Q4 {
    public String removeDuplicates(String s) {
        char[] st = new char[s.length()];
        int top = -1;

        for (char c : s.toCharArray()) {
            if (top >= 0 && st[top] == c) {
                top--; // Remove the duplicate
            } else {
                st[++top] = c; // Add the character to the stack
            }
        }

        return new String(st, 0, top + 1);
    }
}



