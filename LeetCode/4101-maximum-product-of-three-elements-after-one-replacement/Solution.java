class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for(int x : nums) {
            long v = Math.abs((long)x);

            if(v > max1) {
                max2 = max1;
                max1 = v;
            }
            else if(v > max2) {
                max2 = v;
            }
        }

        return max1 * max2 * 100000;
    }
}