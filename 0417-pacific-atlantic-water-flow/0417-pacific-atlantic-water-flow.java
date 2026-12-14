class Solution {
    static int[] dx={-1,1,0,0};
    static int[] dy={0,0,-1,1};
    public static void dfs(int x,int y,boolean[][] grid,int[][] h,int n,int m){
        grid[x][y]=true;
        for(int i=0;i<4;i++){
            int nx=x+dx[i];
            int ny=y+dy[i];
            if(nx>=0&&nx<n&&ny>=0&&ny<m&&!grid[nx][ny]&&h[nx][ny]>=h[x][y]){
                dfs(nx,ny,grid,h,n,m);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] h) {
        int n=h.length;
        int m=h[0].length;
        boolean[][] pacific=new boolean[n][m];
        boolean[][] atlantic=new boolean[n][m];
        for(int i=0;i<n;i++){
            dfs(i,0,pacific,h,n,m);
            dfs(i,m-1,atlantic,h,n,m);
        }
        for(int i=0;i<m;i++){
            dfs(0,i,pacific,h,n,m);
            dfs(n-1,i,atlantic,h,n,m);
        }
        List<List<Integer>> result=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(pacific[i][j]&&atlantic[i][j]){
                    result.add(Arrays.asList(i,j));
                }
            }
        }
        return result;

        
    }
}