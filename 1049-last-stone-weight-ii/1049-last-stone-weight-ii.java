class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum=0;
        for(int num:stones){
            sum+=num;
        }
        int target=sum/2;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;
        for(int num:stones){
            for(int s=target;s>=num;s--){
                dp[s]=dp[s]||dp[s-num];

            }
        }
        for(int s=target;s>=0;s--){
            if(dp[s]){
                return sum-(2*s);
            }
        }
        return -1;
        
    }
}