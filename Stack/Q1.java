// q1 implement stack using an array
package Stack;

public class Q1 {
    public int calPoints(String[] operations) {
        int[] st = new int[operations.length];
        int top = -1;

        for (String op : operations) {
            if (op.equals("C")) {
                top--;
            } else if (op.equals("D")) {
                st[top + 1] = 2 * st[top];
                top++;
            } else if (op.equals("+")) {
                st[top + 1] = st[top] + st[top - 1];
                top++;
            } else {
                st[++top] = Integer.parseInt(op);
            }
        }

        int ans = 0;
        for (int i = 0; i <= top; i++) ans += st[i];
        return ans;
    }
}
