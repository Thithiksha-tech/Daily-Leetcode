class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        for(int num:nums){
            sum+=num;
        }
        if(sum<Math.abs(target)){
            return 0;
        }
        
        int t=(sum+target)/2;
        if((sum+target)%2!=0){
            return 0;
        }
        int[] dp=new int[t+1];
        dp[0]=1;
        for(int num:nums){
            for(int s=t;s>=num;s--){
                dp[s]+=dp[s-num];
            }
        }
        return dp[t];
        
    }
}