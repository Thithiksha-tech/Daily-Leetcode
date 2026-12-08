class Solution {
    // public boolean solve(int ind,int[] nums,int target){
    //     if(target==0){
    //         return true;
    //     }
    //     if(ind>nums.length||target<0){
    //         return false;
    //     }
    //     for(int i=ind;i<nums.length;i++){
    //         if(nums[i]<=target){
    //             if(solve(i+1,nums,target-nums[i])){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }
    public boolean canPartition(int[] nums) {
        int sum=0;
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        if(sum%2!=0){
            return false;
        }
        int target=sum/2;
        boolean[][] dp=new boolean[n+1][target+1];
        dp[0][0]=true;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=target;j++){

                boolean nonpick=dp[i-1][j];
                boolean pick=false;
                if(nums[i-1]<=j){
                    pick=dp[i-1][j-nums[i-1]];
                }
                dp[i][j]=nonpick||pick;
            }
        }
        return dp[n][target];
        

        
    }
}