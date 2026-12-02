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
    static boolean isvalid;
    public static void traverse(int sum,TreeNode root,int t){
        //root to leaf
        if(root==null){
            return;
        }
        sum+=root.val;
        if(root.left==null&&root.right==null){
            if(sum==t){
                isvalid=true;
            }
            return;
        }
        
        // sum+=root.val;
        traverse(sum,root.left,t);
        traverse(sum,root.right,t);
        
        
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        isvalid=false;
        
        traverse(0,root,targetSum);
        return isvalid;
        
    }
}