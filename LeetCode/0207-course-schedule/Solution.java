class Solution {
    public boolean canFinish(int n, int[][] pre) {
        int len=pre.length;
        int[] indeg=new int[n];
        @SuppressWarnings("unchecked")
        ArrayList<int[]>[] arr=new ArrayList[n];
        for(int i=0;i<n;i++){
            arr[i]=new ArrayList<>();
        }

        // ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<len;i++){
            int u=pre[i][0];
            int v=pre[i][1];
            indeg[v]++;
            arr[u].add(new int[]{v});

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
            for(int[] v:arr[cur]){
                int vo=v[0];
                
                    indeg[vo]--;
                    if(indeg[vo]==0){
                        q.add(vo);
                      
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