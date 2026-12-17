class Solution {
    public int longestCycle(int[] edges) {
        int n=edges.length;
        int[] vis=new int[n+1];
        int longestcycle=-1;
        int pathid=0;
        int[] depth=new int[n+1];
        for(int i=0;i<n;i++){
            if(vis[i]!=0){
                continue;

            }
            int cur=i;
            int curdist=0;
            pathid++;
            while(cur!=-1&&vis[cur]==0){
                vis[cur]=pathid;
                depth[cur]=curdist;
                curdist++;
                cur=edges[cur];
                
            }
            if(cur!=-1&&vis[cur]==pathid){
                int cl=curdist-depth[cur];
                longestcycle=Math.max(longestcycle,cl);
            }
            
        
        }
        return longestcycle;
        
    }
}