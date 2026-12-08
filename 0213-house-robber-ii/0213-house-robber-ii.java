class Solution {
    public int solve(int[] nums,int st,int ed){
        int[] dp=new int[ed];
        dp[st]=nums[st];
        dp[st+1]=Math.max(dp[st],nums[st+1]);
      
        for(int i=st+2;i<ed;i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+nums[i]);
        }
        return dp[ed-1];
    }
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        if(n<=1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);

        }
        int ans=Math.max(solve(nums,1,n),solve(nums,0,n-1));
        return ans;
        
    }
}