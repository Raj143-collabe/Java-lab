// valid parentheses


public class Q3 {
    public boolean isValid(String s) {
        char[] st = new char[s.length()];
        int top = -1;

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                st[++top] = c;
            } else {
                if (top < 0) return false;
                char last = st[top--];
                if ((c == ')' && last != '(') ||
                    (c == '}' && last != '{') ||
                    (c == ']' && last != '[')) {
                    return false;
                }
            }
        }

        return top == -1;
    }
}



