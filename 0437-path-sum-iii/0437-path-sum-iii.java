/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    static int count=0;
    public static void dfs(TreeNode root,long sum,HashMap<Long,Integer> map,int t){
        if(root==null){
            return;
        }
        sum+=root.val;
        long needed=sum-t;
        if(map.containsKey(needed)){
            count+=map.get(needed);

        }
        map.put(sum,map.getOrDefault(sum,0)+1);
        
        dfs(root.left,sum,map,t);
        dfs(root.right,sum,map,t);
        map.put(sum,map.get(sum)-1);
        

    }
    public int pathSum(TreeNode root, int targetSum) {
        count=0;
        if(root==null){
            return 0;
        }
        long sum=0;
        
        //targetsumm approach
        HashMap<Long,Integer> map=new HashMap<>();
        map.put(0L,1);
       
        dfs(root,sum,map,targetSum);
        return count;

        
    }
}