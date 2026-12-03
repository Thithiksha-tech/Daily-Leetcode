class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<m;i++){
            int val=nums2[i];
            for(int j=i+1;j<m;j++){
                if(nums2[j]>val){
                    map.put(val,nums2[j]);
                    break;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(map.containsKey(nums1[i])){
                nums1[i]=map.get(nums1[i]);
            }
            else{
                nums1[i]=-1;
            }
        }
        return nums1;

        
        
    }
}