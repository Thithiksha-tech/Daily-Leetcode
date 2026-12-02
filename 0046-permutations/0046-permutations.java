class Solution {
    public static List<List<Integer>> permute(int ind,int[] nums,List<List<Integer>> res,int n,ArrayList<Integer> ans,boolean[] vis){
        if(ans.size()==n){
            res.add(new ArrayList<>(ans));
            return res;
        }
        for(int i=0;i<n;i++){
            if(vis[i]){
                continue;
            }
            vis[i]=true;
            ans.add(nums[i]);
            permute(i+1,nums,res,n,ans,vis);
            ans.remove(ans.size()-1);
            vis[i]=false;
            // permute(ind+1,nums,res,n,ans);
        }
        return  res;
        
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;
        boolean[] vis=new boolean[n];
        return permute(0,nums,ans,n,new ArrayList<>(),vis);
    }
}