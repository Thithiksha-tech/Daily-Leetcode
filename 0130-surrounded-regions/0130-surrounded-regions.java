class Solution {
    static int[] dx={-1,1,0,0};
    static int[] dy={0,0,-1,1};
    public static void dfs(int x,int y,char[][] b,int n,int m,boolean[][] vis){
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{x,y});
        vis[x][y]=true;
        b[x][y]='#';
        while(!q.isEmpty()){
            int[] cur=q.poll();
            int ex=cur[0];
            int ey=cur[1];
            for(int i=0;i<4;i++){
                int nx=ex+dx[i];
                int ny=ey+dy[i];
                if(nx>=0&&nx<n&&ny>=0&&ny<m&&!vis[nx][ny]&&b[nx][ny]=='O'){
                    b[nx][ny]='#';
                    q.add(new int[]{nx,ny});
                    vis[nx][ny]=true;

                }
            }

        }
    }
    public void solve(char[][] b) {
        int n=b.length;
        int m=b[0].length;
        boolean[][] vis=new boolean[n][m];

        for(int i=0;i<m;i++){
            if(b[0][i]=='O'&&!vis[0][i]){
                dfs(0,i,b,n,m,vis);
            }
            if(b[n-1][i]=='O'&&!vis[n-1][i]){
                dfs(n-1,i,b,n,m,vis);
            }
        }
        for(int i=0;i<n;i++){
            if(b[i][0]=='O'&&!vis[i][0]){
                dfs(i,0,b,n,m,vis);
            }
            if(b[i][m-1]=='O'&&!vis[i][m-1]){
                dfs(i,m-1,b,n,m,vis);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(b[i][j]=='#'){
                    b[i][j]='O';
                }
                else if(b[i][j]=='O'){
                    b[i][j]='X';
                }
            }
        }
        
    }
}