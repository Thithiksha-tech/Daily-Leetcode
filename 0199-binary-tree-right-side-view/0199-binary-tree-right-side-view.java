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
    static List<Integer> ans;
    public static TreeNode solve(TreeNode root,Queue<TreeNode> q){
        if(root==null){
            return null;
        }
        
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){

                TreeNode cur=q.poll();
                if(i==0){
                    ans.add(cur.val);
                }
                
                if(cur.right!=null){
                    q.add(cur.right);

                }
                if(cur.left!=null){
                    q.add(cur.left);
                }
            }
        }

        //     }
        // }
        // ans.add(root.val);
        // TreeNode cur=q.poll();
        // if(root.right!=null){
        //     root=solve(root.right,q);

        // }
        //     if(root.left!=null){
        //         root=solve(root.left,q);
        //     }
        
        return root;
        
    }
    public List<Integer> rightSideView(TreeNode root) {
        ans=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        solve(root,q);
        return ans;
        
    }
}