class Solution {
    public int appendCharacters(String s, String t) {
        int l=0;
        int r=0;
        if(t.length()==1&&s.contains(t)){
            return 0;
        }
        while(r<t.length()&&l<s.length()){
            if(s.charAt(l)==t.charAt(r)){
            
                r++;
            }
            l++;
        }
        return t.length()-r;
        
    }
}