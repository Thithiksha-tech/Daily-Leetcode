class Solution {
    static int count=0;
    public static boolean isvalid(String[][] b,int row,int col,int n){
        int r=row;
        int c=col;
        while(c>=0&&r>=0){
            if(b[r][c].equals("Q")){
                return false;
            }
            r--;
            c--;
        }
        r=row;
        c=col;
        while(c>=0){
            if(b[r][c].equals("Q")){
                return false;
            }
           
            c--;
        }
        r=row;
        c=col;
        while(c>=0&&r<n){
            if(b[r][c].equals("Q")){
                return false;
            }
            r++;
            c--;
        }
        return true;
    }
    public static void solve(int col,int n,List<List<String>> ans,String[][] b){
        if(col==n){
            count++;
            return;
        }
        for(int row=0;row<n;row++){
            if(isvalid(b,row,col,n)){
                b[row][col]="Q";
                solve(col+1,n,ans,b);
                b[row][col]=".";
            }
        }
    }
    public int totalNQueens(int n) {
        String[][] b=new String[n][n];
        for(String[] c:b){
            Arrays.fill(c,".");

        }
        count=0;
        List<List<String>> ans=new ArrayList<>();
        List<String> res=new ArrayList<>();
        solve(0,n,ans,b);
        return count;
        
    }
}