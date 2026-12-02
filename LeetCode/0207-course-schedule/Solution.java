class Solution {
    public boolean canFinish(int n, int[][] pre) {
        int len=pre.length;
        int[] indeg=new int[n];
        int[][] g=new int[n][n];

        // ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<len;i++){
            int u=pre[i][0];
            int v=pre[i][1];
            indeg[v]++;
            g[u][v]=1;

        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indeg[i]==0){
                q.add(i);
            
                
            }
        }
        while(!q.isEmpty()){
            int cur=q.poll();
            // ans.add(cur);
            for(int v=0;v<n;v++){
                if(g[cur][v]==1){
                    indeg[v]--;
                    if(indeg[v]==0){
                        q.add(v);
                      
                    }
                }
            }
        }
        for(int i=0;i<n;i++){
            if(indeg[i]!=0){
                return false;
            }
        }
        return true;
        
    }
}