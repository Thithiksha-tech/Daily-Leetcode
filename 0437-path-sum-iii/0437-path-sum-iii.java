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
    public static void dfs(TreeNode root,int t,long sum,HashSet<TreeNode> set){
        if(root==null){
            return;
        }
       
        sum+=root.val;
        if(sum==t){
            count++;
        }
        
        dfs(root.left,t,sum,set);
        dfs(root.right,t,sum,set);

        

        // while(root.left!=null||root.right!=null){
        //     if(!set.contains(root.left)){
            
        //         dfs(root.left,t,sum,set);
        //     }
        //     if(!set.contains(root.right)){
        //         dfs(root.right,t,sum,set);
        //     }
        // }
    }
    public int pathSum(TreeNode root, int targetSum) {
        count=0;
        if(root==null){
            return 0;
        }
        
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        
        while(!q.isEmpty()){
            TreeNode curr=q.poll();
            
            dfs(curr,targetSum,0L,new HashSet<>());

        
            
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            } 

        }
        // for(TreeNode curr:ans){
        //     dfs(curr,targetSum,0,new HashSet<>());
        // }
        // // dfs(curr,targetSum,0,new HashSet<>());
        return count;
        
    }
}