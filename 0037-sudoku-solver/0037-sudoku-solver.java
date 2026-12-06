class Solution {
    public static boolean isvalid(int row,int col,char c,char[][] b){
        for(int i=0;i<9;i++){
            if(b[row][i]==c){
                return false;
            }
        }
        for(int i=0;i<9;i++){
            if(b[i][col]==c){
                return false;
            }
        }
        for(int i=0;i<9;i++){
            if(b[3*(row/3)+(i/3)][3*(col/3)+(i%3)]==c){
                return false;
            }
            
        }
        return true;
    }
    public static boolean solve(char[][] b){
        for(int i=0;i<b.length;i++){
            for(int j=0;j<b[0].length;j++){
                if(b[i][j]=='.'){
                    for(char c='1';c<='9';c++){
                        if(isvalid(i,j,c,b)){
                            b[i][j]=c;
                            if(solve(b)){
                                return true;
                            }
                            b[i][j]='.';
                            
                        }
                        
                        
                    }
                    return false;

                }

            }
        }
        return true;
    }
    public void solveSudoku(char[][] board) {
        solve(board);
        return;
        
    }
}