class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int[] duration={1,7,30};
        int max=0;
        for(int d:days){
            max=Math.max(max,d);
        }
        int[] dp=new int[max+1];
        boolean[] traveldays=new boolean[max+1];
        for(int d:days){
            traveldays[d]=true;
        }
        dp[0]=0;

        for(int i=1;i<=max;i++){
            if(!traveldays[i]){
                dp[i]=dp[i-1];
                continue;
            }
            dp[i]=Integer.MAX_VALUE;
            for(int j=0;j<costs.length;j++){
                dp[i]=Math.min(dp[i],dp[Math.max(0,i-duration[j])]+costs[j]);
            }
        }
        return dp[max];
        
    }
}