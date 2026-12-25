class Solution {
    public int minCostClimbingStairs(int[] arr) {
        int[] dp = new int[arr.length+2];
        Arrays.fill(dp,-1);
        int one = cost(arr,0,dp);
        Arrays.fill(dp,-1);
        int two = cost(arr,1,dp);
        return Math.min(one,two);
    }
    public static int cost(int[] arr, int idx,int[] dp){
        if(idx>arr.length-1){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int take1 = cost(arr,idx+1,dp);
        int take2 = cost(arr,idx+2,dp);
        return dp[idx] = arr[idx] + Math.min(take1,take2);
    }
}