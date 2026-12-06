class Solution {
    public static void solve(int ind,int target,int[] nums,List<List<Integer>> ans,List<Integer> res){
        if(target==0){
            ans.add(new ArrayList<>(res));
            return;
        }
        for(int i=ind;i<nums.length;i++){
            if(i>ind&&nums[i]==nums[i-1]){
                continue;
            }
            if(target>=nums[i]){
                res.add(nums[i]);
                solve(i+1,target-nums[i],nums,ans,res);
                res.remove(res.size()-1);

            }
        }
    }
    public List<List<Integer>> combinationSum2(int[] c, int target) {
        Arrays.sort(c);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> res=new ArrayList<>();
        solve(0,target,c,ans,res);
        return ans;

        
    }
}