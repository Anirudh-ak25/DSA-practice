
class Solution {
    public int minCostClimbingStairs(int[] cost) {

        int dp[]=new int[cost.length];
        int n=cost.length;
        Arrays.fill(dp,-1);
        dp[0]=cost[0];
        dp[1]=cost[1];

        return Math.min(bt(n-1,cost,dp),bt(n-2,cost, dp));
               
    }
int bt(int n, int cost[],int dp[]){
    if (n<2)
        return cost[n];
    if(dp[n]!=-1)
        return dp[n];
    return dp[n]=cost[n]+Math.min(bt(n-1,cost,dp),bt(n-2,cost, dp));
}
    
}