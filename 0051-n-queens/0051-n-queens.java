class Solution {
    // public static boolean isvalid(String[][] b,int row,int col,int n){
    //     int r=row;
    //     int c=col;
    //     while(c>=0&&r>=0){
    //         if(b[r][c].equals("Q")){
    //             return false;
    //         }
    //         r--;
    //         c--;
    //     }
    //     r=row;
    //     c=col;
    //     while(c>=0){
    //         if(b[r][c].equals("Q")){
    //             return false;
    //         }
           
    //         c--;
    //     }
    //     r=row;
    //     c=col;
    //     while(c>=0&&r<n){
    //         if(b[r][c].equals("Q")){
    //             return false;
    //         }
    //         r++;
    //         c--;
    //     }
    //     return true;
    // }
    public static void solve(int col,int n,List<List<String>> ans,String[][] b,int[] leftrow,int[] lowerleft,int[] upperleft){
        if(col==n){
            List<String> res=new ArrayList<>();
            for(String[] s:b){
                res.add(String.join("",s));
            }
            ans.add(res);
            return;
        }
        for(int row=0;row<n;row++){
           if(leftrow[row]==0&&lowerleft[row+col]==0&&upperleft[(n-1)+(col-row)]==0){
            b[row][col]="Q";
            leftrow[row]=1;
            lowerleft[row+col]=1;
            upperleft[(n-1)+(col-row)]=1;
            solve(col+1,n,ans,b,leftrow,lowerleft,upperleft);
            b[row][col]=".";
            leftrow[row]=0;
            lowerleft[row+col]=0;
            upperleft[(n-1)+(col-row)]=0;

           }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        String[][] b=new String[n][n];
        for(String[] c:b){
            Arrays.fill(c,".");

        }
        List<List<String>> ans=new ArrayList<>();
        List<String> res=new ArrayList<>();
        int[] leftrow=new int[n];
        int[] lowerleft=new int[2*n];
        int[] upperleft=new int[2*n];

        solve(0,n,ans,b,leftrow,lowerleft,upperleft);
        return ans;
        
    }
}