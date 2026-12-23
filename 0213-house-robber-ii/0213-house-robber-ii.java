class Solution {
    public int rob(int[] arr) {
        int[] dp = new int[arr.length];
        Arrays.fill(dp,-1);
        int n = arr.length-1;
        if(arr.length==1){
            return arr[0];
        }
        int nottakelasthouse = robbery(arr,0,n-1,dp);
        Arrays.fill(dp, -1);
        int takelasthouse = robbery(arr,1,n,dp);
        return  Math.max(nottakelasthouse,takelasthouse);

    }
    public int robbery(int[] arr,int idx,int end,int[] dp){
        if(idx>end){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int include = arr[idx]+robbery(arr,idx+2,end,dp);
        int exclude = robbery(arr,idx+1,end,dp);
        return dp[idx] = Math.max(include,exclude);

    }
}