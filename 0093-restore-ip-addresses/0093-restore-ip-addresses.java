class Solution {
    public static void solve(String s,int ind,int part,List<String> path,List<String> ans){
        if(part==4){
            if(ind==s.length()){
                ans.add(String.join(".",path));
            }
            return;
        }
        for(int end=ind+1;end<=Math.min(ind+3,s.length());end++){
            String segment=s.substring(ind,end);
            if(segment.length()>1&&segment.charAt(0)=='0'){
                break;
            }
            int num=Integer.parseInt(segment);
            if(num>255){
                break;

            }
            path.add(segment);
            solve(s,end,part+1,path,ans);
            path.remove(path.size()-1);
        }
    }
    public List<String> restoreIpAddresses(String s) {
        List<String> ans=new ArrayList<>();
        solve(s,0,0,new ArrayList<>(),ans);
        return ans;
        
    }
}