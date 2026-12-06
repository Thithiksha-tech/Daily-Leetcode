class Solution {
    public static void solve(int ind,int[] nums,List<List<Integer>> ans,List<Integer> res,boolean[] vis){
        if(ind==nums.length){
            ans.add(new ArrayList<>(res));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(vis[i]){
                continue;
            }
            res.add(nums[i]);
            vis[i]=true;
            solve(ind+1,nums,ans,res,vis);
            res.remove(res.size()-1);
            vis[i]=false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> res=new ArrayList<>();
        boolean[] vis=new boolean[nums.length];
        solve(0,nums,ans,res,vis);
        return ans;
        
    }
}