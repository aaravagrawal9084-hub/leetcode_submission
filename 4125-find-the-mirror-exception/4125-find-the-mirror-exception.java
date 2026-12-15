class Solution {
    public int findMirrorException(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<arr.length;i++){
            set.add(arr[i]);
        }
        for(int i = 0;i<arr.length;i++){
            int r = reverse(arr[i]);
            if(!set.contains(r)){
                return arr[i];
            }
        }
        return -1;
    }
    public static int reverse(int n){
        int rev = 0;
        while(n!=0){
            int ld = n%10;
            rev = rev *10 + ld;
            n = n/10;
        }
        return rev;
        
    }
}