class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {
            int ch = num.charAt(i) - '0';

            while (!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }

            st.push(ch);
        }

        // Remove remaining k digits
        while (!st.isEmpty() && k > 0) {
            st.pop();
            k--;
        }

        // Construct the result in O(n)
        StringBuilder sb = new StringBuilder();

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        sb.reverse();

        // Find the first non-zero digit
        int i = 0;

        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }

        // Return result without leading zeros
        return i == sb.length() ? "0" : sb.substring(i);
    }
}



