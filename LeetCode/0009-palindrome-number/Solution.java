class Solution {
    public boolean isPalindrome(int x) {
        String s=String.valueOf(x);
        int len=s.length();
        int l=0;
        int h=len-1;
        while(l<h){
            if(s.charAt(l)==s.charAt(h)){
                l++;
                h--;
            }
            else{
                return false;
            }
        }
        return true;
        
    }
}