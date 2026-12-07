class Solution {
    static long MOD=1000000007;
    public long power(long base,long exp){
        long result=1;
        while(exp>0){
            if(exp%2==1){
                result=(result*base)%MOD;

            }
            base=(base*base)%MOD;
            exp/=2;
        }
        return result;
    }
    public int countGoodNumbers(long n) {
        long even=(n+1)/2;
        long odd=n/2;
        long a=power(5,even);
        long b=power(4,odd);
        long ans=(a*b)%MOD;
        return (int)ans;
        
    }
}