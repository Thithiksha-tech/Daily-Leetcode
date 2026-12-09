class Solution {
    public int change(int amt, int[] coins) {
        int n=coins.length;
      
        // int[][] dp=new int[n+1][amt+1];
        // for(int i=1;i<=n;i++){
        //     for(int s=1;s<=amt;s++){
        //         if(coins[i-1]<=s){
        //             int coin=coins[i-1];
        //             dp[i][s]+=dp[i][s-coin];
                    
        //         }
                
        //     }
        // }
        // return dp[n][amt];
        int[] dp=new int[amt+1];
        dp[0]=1;
        for(int coin:coins){
            for(int s=coin;s<=amt;s++){
                dp[s]+=dp[s-coin];
            }
        }
        return dp[amt];
        
    }
}