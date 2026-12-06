class Solution {
    public static void solve(int ind,int n,int k,List<List<Integer>> ans,List<Integer> res){
        if(res.size()==k){
            ans.add(new ArrayList<>(res));
            return;
        }
        for(int i=ind;i<=n;i++){
            res.add(i);
            solve(i+1,n,k,ans,res);
            res.remove(res.size()-1);
        }
        
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> res=new ArrayList<>();
        solve(1,n,k,ans,res);
        return ans;
        
    }
}