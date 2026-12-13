class Solution {
    public String replaceDigits(String s) {
        char[] ch=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            int shift=ch[i]-'0';
            char val=(char)(ch[i-1]+shift);
            ch[i]=val;

        }
        return new String(ch);
        
    }
}