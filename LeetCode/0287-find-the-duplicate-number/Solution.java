class Solution {
    public int findDuplicate(int[] nums) {
        int[] count = new int[nums.length];

        for(int x : nums) {
            count[x] ++;
            if(count[x] == 2) return x;
        }
        return 0;

    }
}