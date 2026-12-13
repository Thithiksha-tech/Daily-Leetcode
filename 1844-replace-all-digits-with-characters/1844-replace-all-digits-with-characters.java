class Solution {
    public String replaceDigits(String s) {
        String str="";
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                str+=s.charAt(i);
                
            }
            else{
            int val=s.charAt(i-1)-'a';
            System.out.print(val);
            int num=s.charAt(i)-'0';
            char ch=(char)(val+num+'a');
            str+=ch;
            }
        }
        return str;
    }
}