class Solution {
    public int coinChange(int[] coins, int amt) {
        int n=coins.length;
        int[] dp=new int[amt+1];
        Arrays.fill(dp,amt+1);
        dp[0]=0;
       
        for(int i=1;i<=amt;i++){
            for(int coin:coins){
                if(i>=coin){
                    dp[i]=Math.min(dp[i],dp[i-coin]+1);

                }
                dp[i]=dp[i];
                
            }
        }
        return dp[amt]==amt+1?-1:dp[amt];
        
    }
}