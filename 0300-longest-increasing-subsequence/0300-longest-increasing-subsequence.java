class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp=new int[nums.length];
        int n=nums.length;
        for(int i=0;i<n;i++){
            dp[i]=1;

        }
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    dp[i]=Math.max(dp[j]+1,dp[i]);
                }
            }
            ans=Math.max(ans,dp[i]);

        }
        return ans;
        
    }
}