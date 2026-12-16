class Solution {
    public int longestCycle(int[] edges) {
        int[] vis=new int[edges.length];
        int[] depth=new int[edges.length];
        int n=edges.length;
        int pathid=0;
        int longestcyc=-1;
        for(int i=0;i<n;i++){
            if(vis[i]!=0){
                continue;
            }
            pathid++;
            int curdist=0;
            int cur=i;
          
            while(cur!=-1&&vis[cur]==0){
                vis[cur]=pathid;
                depth[cur]=curdist;
                curdist++;
                cur=edges[cur];

            }
            if(cur!=-1&&vis[cur]==pathid){
                int cl=curdist-depth[cur];
                longestcyc=Math.max(longestcyc,cl);
            }
            
        }
        return longestcyc;
    }
}