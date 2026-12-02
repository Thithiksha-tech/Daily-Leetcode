class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp=new boolean[s.length()+1];
        dp[0]=true;
        for(int i=0;i<s.length();i++){
            if(!dp[i]){
                continue;
            }
            for(String v:wordDict){
                boolean match=true;
                if(i+v.length()<=s.length()){
                    for(int j=0;j<v.length();j++){
                        if(v.charAt(j)!=s.charAt(i+j)){
                            match=false;
                            break;
                        }
                    }
                    if(match){
                        dp[i+v.length()]=true;
                    }
                }
                
                
            }
        }
        return dp[s.length()];
        
    }
}