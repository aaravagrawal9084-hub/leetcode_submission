class Solution {
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(st.size()==0){
                st.push((int)(ch));
            }
            else if((st.peek()-1==(int)(ch)) || st.peek()+1==(int)(ch) || (st.peek()=='z' && ch=='a') || (st.peek()=='a' && ch=='z')){
                st.pop();
            }
            else{
                st.push((int)(ch));
            }
        }
        while(st.size()!=0){
           char bh = (char) st.pop().intValue();
           sb.append(bh);
        }
        sb.reverse();
        return sb.toString();
    }
}