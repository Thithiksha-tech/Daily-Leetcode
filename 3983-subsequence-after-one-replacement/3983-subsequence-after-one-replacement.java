class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int l0=0;
        int l1=0;
        int r=0;
        while(s.length()>l1&&t.length()>r){
            //checking for replacement
            if(s.charAt(l1)==t.charAt(r)){
                l1++;
            }
            //confirming if replacement posiible
            l1=Math.max(l0+1,l1);
            //without replcament
            if(s.charAt(l0)==t.charAt(r)){
                l0++;
            }
            r++;
        }
        
        
        return l1==s.length();
        
    }
}