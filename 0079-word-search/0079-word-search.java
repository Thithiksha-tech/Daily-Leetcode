class Solution {
    static int[] dx={-1,1,0,0};
    static int[] dy={0,0,-1,1};
    public static boolean solve(int x,int y,String word,char[][] b,int ind,boolean[][] vis){
        if(ind==word.length()){
            return true;
        }
        if(x<0||x>=b.length||y<0||y>=b[0].length){
            return false;
        }
        if(vis[x][y]){
            return false;
        }
        if(b[x][y]!=word.charAt(ind)){
            return false;
        }
        vis[x][y]=true;
        boolean f=solve(x-1,y,word,b,ind+1,vis)||solve(x+1,y,word,b,ind+1,vis)||solve(x,y-1,word,b,ind+1,vis)||solve(x,y+1,word,b,ind+1,vis);
        vis[x][y]=false;
        return f;


    }
    public boolean exist(char[][] board, String word) {

        boolean[][] vis=new boolean[board.length][board[0].length];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(solve(i,j,word,board,0,vis)){
                    return true;
                }
            
                
            }
        }
        return false;
        
    }
}