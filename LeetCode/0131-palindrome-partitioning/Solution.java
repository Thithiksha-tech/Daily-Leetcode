class Solution {
    public static boolean ispalindrome(int st,int ed,String s){
        
        while(st<=ed){
            if(s.charAt(st)!=s.charAt(ed)){
                return false;
            }
            st++;
            ed--;
        }
        return true;
    }
    public static void func(int index,String s,ArrayList<String> res,List<List<String>> ans){
        if(index==s.length()){
            ans.add(new ArrayList<>(res));
            return;
        }
        for(int i=index;i<s.length();i++){
            if(ispalindrome(index,i,s)){
                res.add(s.substring(index,i+1));
                func(i+1,s,res,ans);
                res.remove(res.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        func(0,s,new ArrayList<>(),ans);
        return ans;
        
    }
}