package Stack;

import java.util.Stack;

public class Q5 {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();

        for (String op : operations) {
            if (op.equals("C")) {
                st.pop();
            } else if (op.equals("D")) {
                st.push(2 * st.peek());
            } else if (op.equals("+")) {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a + b);
            } else {
                st.push(Integer.parseInt(op));
            }
        }

        int ans = 0;
        for (int score : st) {
            ans += score;
        }
        return ans;
    }
}
