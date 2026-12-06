class Solution {
    static int[] dx={-1,1,0,0};
    static int[] dy={0,0,-1,1};
    public static boolean solve(int row,int col,String word,char[][] b,int ind,boolean[][] vis){
        
        if(b[row][col]!=word.charAt(ind)){
            return false;
        }
        if(ind==word.length()-1){
            return true;
        }
       
        for(int i=0;i<4;i++){
            int nx=row+dx[i];
            int ny=col+dy[i];
            if(nx>=0&&nx<b.length&&ny>=0&&ny<b[0].length&&!vis[nx][ny]){
                vis[nx][ny]=true;
                
                if(solve(nx,ny,word,b,ind+1,vis)){
                    return true;
                }
                vis[nx][ny]=false;
            }
        }

        return false;

    }
    public boolean exist(char[][] board, String word) {

        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
            
                if(board[i][j]==word.charAt(0)){
                    boolean[][] vis=new boolean[board.length][board[0].length];
                    vis[i][j]=true;
                    if(word.length()==1){
                        return true;
                    }
                    if(solve(i,j,word,board,0,vis)){
                        return true;
                    }
                    vis[i][j]=false;
                }
            }
        }
        return false;
        
    }
}