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
    int preindex=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode construct(int[] inorder,int[] preorder,int i,int n){
        if(i>n){
            return null;
        }
       
        int rootval=preorder[preindex];
        preindex++;
        TreeNode root=new TreeNode(rootval);
        int index=map.get(rootval);
        root.left=construct(inorder,preorder,i,index-1);
        root.right=construct(inorder,preorder,index+1,n);
        return root;
        

    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return construct(inorder,preorder,0,inorder.length-1);
    }
}