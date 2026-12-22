class Solution {
    public int minCostClimbingStairs(int[] arr) {
        int[] dp = new int[arr.length+1];
        Arrays.fill(dp,-1);
        return Math.min(cost(arr,0,dp),cost(arr, 1,dp));
    }
    public static int cost(int[] arr, int idx,int[] dp) {
        if (idx >= arr.length) {
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int oneStep = arr[idx] + cost(arr,idx+1,dp);
        int twoStep = arr[idx] + cost(arr, idx+2,dp);
        return dp[idx] = Math.min(oneStep,twoStep);
    }
}