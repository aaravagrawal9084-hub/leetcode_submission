class Solution {
    public String removeKdigits(String s, int k) {
        StringBuilder sb = new StringBuilder();
        Stack<Integer> st = new Stack<>();
        if (s.length() == k) {
            return "0";
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int n = ch - '0';
            while (st.size() != 0 && k != 0 && st.peek() > n) {
                st.pop();
                k--;
            }
            st.push(n);
        }
        while (k != 0) {
            k--;
            st.pop();
            
        }
        while (st.size() != 0) {
            sb.append(st.pop());
        }
        sb.reverse();
        int i = 0;
        while (i < sb.length() - 1 && sb.charAt(i) == '0') {
            i++;
        }
        return sb.substring(i);
    }
}