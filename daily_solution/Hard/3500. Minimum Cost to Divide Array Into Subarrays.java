class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        //prefix sum of all nums and cost array
        int pre[]=new int[n+1];
        int cpre[]=new int[n+1];

        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+nums[i];
            cpre[i+1]=cpre[i]+cost[i];
        }
        //use dynammic programming for find the minimum total cost
        long dp[]=new long[n+1];

        for(int i=n-1;i>=0;i--){
            dp[i]=Long.MAX_VALUE;
            for(int j=n;j>i;j--){
                long curr = (long) pre[j]*(cpre[j]-cpre[i])+(long)k*(cpre[n]-cpre[i])+dp[j];
                if(curr<dp[i]) dp[i]=curr;
            }
        }
        return dp[0];
    }
}
