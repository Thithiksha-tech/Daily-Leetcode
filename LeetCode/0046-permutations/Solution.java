class Solution {
    static List<List<Integer>> ans=new ArrayList<>();
    public static void solve(int[]nums,ArrayList<Integer> p,boolean[] vis){
        if(p.size()==nums.length){
            ans.add(new ArrayList<>(p));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(vis[i]){
                continue;
            }
            vis[i]=true;
            p.add(nums[i]);
            solve(nums,p,vis);
            p.remove(p.size()-1);
            vis[i]=false;
        }
        
    }
    public List<List<Integer>> permute(int[] nums) {
        ans.clear();
        boolean[] vis=new boolean[nums.length];
        solve(nums,new ArrayList<>(),vis);
        return ans;
        
    }
}