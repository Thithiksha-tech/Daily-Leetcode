class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        // no of 1 and no of 0-> restrictions
        int[][] dp=new int[m+1][n+1];
        for(String str:strs){
            char[] ch=str.toCharArray();
            int zeros=0;
            int ones=0;
            for(int i=0;i<ch.length;i++){
                if(ch[i]=='0'){
                    zeros++;
                }
                else{
                    ones++;
                }
            }
            for(int z=m;z>=zeros;z--){
                for(int o=n;o>=ones;o--){
                    dp[z][o]=Math.max(dp[z][o],1+dp[z-zeros][o-ones]);
                }
            }
        }
        return dp[m][n];
        
    }
}