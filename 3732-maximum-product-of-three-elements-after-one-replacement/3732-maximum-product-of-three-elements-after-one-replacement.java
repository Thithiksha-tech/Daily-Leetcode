class Solution {
    public long maxProduct(int[] nums) {
        long max=0;
        long maxval=100000L;
        long max1=0;
        long max2=0;
   
        for(int i=0;i<nums.length;i++){
            
            long num=Math.abs((long)nums[i]);
            if(num>max1){
                max2=max1;
                max1=num;
            }
            else if(num>max2){
                max2=num;
            }
            
          
        }
        return max1*max2*maxval;
        
    }
}