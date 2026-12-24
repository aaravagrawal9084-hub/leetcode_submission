class Solution {
    public boolean canJump(int[] arr) {
        Boolean[] dp = new Boolean[arr.length];
        boolean check = false;
        return jump(arr, 0, check, dp);
    }
    public static boolean jump(int[] arr, int idx,
                               boolean check, Boolean[] dp) {
        if(idx >= arr.length - 1){
            return true;
        }
        if(dp[idx] != null){
            return dp[idx];
        }
        if(arr[idx] == 0){
            dp[idx] = false;
            return false;
        }
        for(int i = 1; i <= arr[idx]; i++){
            check = jump(arr, idx + i, check, dp);
            if(check == true){
                dp[idx] = true;
                return true;
            }
        }
        dp[idx] = false;
        return dp[idx];
    }
}