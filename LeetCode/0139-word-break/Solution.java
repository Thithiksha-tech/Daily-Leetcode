class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp=new boolean[s.length()+1];
        dp[0]=true;
        
        for(int i=0;i<=s.length();i++){
            if(!dp[i]){
                continue;
            }
            for(String w:wordDict){
                if(i+w.length()<=s.length()){
                    boolean match=true;
                    for(int j=0;j<w.length();j++){
                        if(s.charAt(i+j)!=w.charAt(j)){
                            match=false;
                            break;
                        }
                    }
                    if(match){
                        dp[i+w.length()]=true;
                    }
                }
            }
        }
        return dp[s.length()];
        
    }
}