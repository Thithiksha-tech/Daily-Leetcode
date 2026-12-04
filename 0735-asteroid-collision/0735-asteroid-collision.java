class Solution {
    public int[] asteroidCollision(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        Stack<Integer> stk=new Stack<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                stk.push(nums[i]);
            }
           
                
            else{
                
                boolean des=false;
                while(!stk.isEmpty()&&stk.peek()>0){
                    if(stk.peek()<Math.abs(nums[i])){
                        stk.pop();
                    }
                    else if(stk.peek()==Math.abs(nums[i])){
                        stk.pop();
                        des=true;
                        break;
                    }
                    else{
                        des=true;
                        break;
                    }

                }
                if(!des){
                    stk.push(nums[i]);
                }
                
            }  
        }
        
    
        
        int[] arr=new int[stk.size()];
        for(int i=stk.size()-1;i>=0;i--){
            arr[i]=stk.pop();
        }
        return arr;
        
    }
}