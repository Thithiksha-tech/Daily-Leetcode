class Solution {
    public static boolean dfs(int node,List<List<Integer>> g,int n,int[] state){
        state[node]=1;
        for(int v:g.get(node)){
            if(state[v]==1){
                return false;
            }
            if(state[v]==0){
                if(!dfs(v,g,n,state)){
                    return false;
                }
                
            }
        }
        state[node]=2;
        return true;
    }
    public boolean canFinish(int n, int[][] pre) {
        List<List<Integer>> g=new ArrayList<>();
        for(int i=0;i<n;i++){
            g.add(new ArrayList<>());
        }
        for(int[] p:pre){
            int u=p[0];
            int v=p[1];
            g.get(u).add(v);
        }
        int[] state=new int[n];
        for(int i=0;i<n;i++){
            if(state[i]==0){
                if(!dfs(i,g,n,state)){
                    return false;
                }
            }
        }
        return true;
        
    }
}