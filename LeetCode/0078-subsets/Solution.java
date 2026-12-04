class Solution {
    public static void solve(int ind,int[] nums,List<List<Integer>> ans,ArrayList<Integer> res){
        
        ans.add(new ArrayList<>(res));
        for(int i=ind;i<nums.length;i++){
        
        
            res.add(nums[i]);
            solve(i+1,nums,ans,res);
            res.remove(res.size()-1);
            // solve(i+1,nums,ans,res);
        }
        
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        
        int n=nums.length;
        solve(0,nums,ans,new ArrayList<>());
        return ans;
        
    }
}