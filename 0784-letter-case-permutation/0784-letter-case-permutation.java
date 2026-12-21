class Solution {
    public List<String> letterCasePermutation(String s) {
        ArrayList<String> ans = new ArrayList<>();
        String k = "";
        lcp(s,k,0,ans);
        return ans;
    }
    public static void lcp(String s,String k, int idx ,ArrayList<String> ans){
         if(idx>s.length()-1){
            ans.add(k);
            return;
        }
        char ch = s.charAt(idx);
        if(Character.isLetter(ch)){
            lcp(s,k+Character.toLowerCase(ch),idx+1,ans);
            lcp(s,k+Character.toUpperCase(ch),idx+1,ans);
        }
        else{
            lcp(s,k+ch,idx+1,ans);
        }
    }
}