class Solution {
    public int shortestPathAllKeys(String[] grid) {
        int  n=grid.length;
        int m=grid[0].length();
        int sr=0;
        int sc=0;
        int target=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                char ch=grid[i].charAt(j);
                if(ch=='@'){
                    sr=i;
                    sc=j;
                }
                if(ch>='a'&&ch<='f'){
                    target|=(1<<(ch-'a'));
                }
            }
        }
        Queue<int[]> q=new LinkedList<>();
        boolean[][][] vis=new boolean[n][m][64];
        q.add(new int[]{sr,sc,0,0});
        vis[sr][sc][0]=true;
        int[] dx={-1,1,0,0};
        int[] dy={0,0,-1,1};
        while(!q.isEmpty()){
            int[] cur=q.poll();
            int r=cur[0];
            int c=cur[1];
            int mask=cur[2];
            int steps=cur[3];
            if(mask==target){
                return steps;
            }
            for(int i=0;i<4;i++){
                int nx=r+dx[i];
                int ny=c+dy[i];
                if(nx>=0&&nx<n&&ny>=0&&ny<m){
                    char ch=grid[nx].charAt(ny);
                    if(ch=='#'){
                        continue;
                    }
                    int newmask=mask;
                    if(ch>='a'&&ch<='z'){
                        newmask=mask|(1<<(ch-'a'));
                    }
                    if(ch>='A'&&ch<='F'){
                        if((mask&(1<<(ch-'A')))==0){
                            continue;
                        }
                    }
                    if(!vis[nx][ny][newmask]){
                        vis[nx][ny][newmask]=true;
                        q.add(new int[]{nx,ny,newmask,steps+1});
                    }
                    
                }
            }
        }
        return -1;

        
    }
}