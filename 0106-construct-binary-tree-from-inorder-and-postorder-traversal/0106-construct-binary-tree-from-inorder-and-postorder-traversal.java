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
    int postind=0;
    
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode solve(int[] postorder,int st,int ed,int n){
        if(st>ed){
            return null;
        }
        
        int rootval=postorder[postind];
        postind--;
        TreeNode root=new TreeNode(rootval);
        int index=map.get(rootval);
        root.right=solve(postorder,index+1,ed,n);
        root.left=solve(postorder,st,index-1,n);
        return root;

    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        postind=inorder.length-1;
        int n=inorder.length;

        return solve(postorder,0,n-1,n);
        
    }
}