class Solution {
    public int[] asteroidCollision(int[] arr) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 0; i < arr.length; i++){
            if(st.size() == 0){
                st.push(arr[i]);
            }
            else if(st.peek() > 0 && arr[i] < 0){
                boolean destroyed = false;
                while(st.size()!=0 && st.peek() > 0&& arr[i] < 0){
                    if(Math.abs(st.peek()) < Math.abs(arr[i])){
                        st.pop();
                    }
                    else if(Math.abs(st.peek()) == Math.abs(arr[i])){
                        st.pop();
                        destroyed = true;
                        break;
                    }
                    else{
                        destroyed = true;
                        break;
                    }
                }
                if(!destroyed){
                    st.push(arr[i]);
                }
            }
            else{
                st.push(arr[i]);
            }
        }
        while(st.size() != 0){
            ans.add(st.pop());
        }
        Collections.reverse(ans);
        int[] brr = new int[ans.size()];
        for(int i = 0; i < brr.length; i++){
            brr[i] = ans.get(i);
        }
        return brr;
    }
}
