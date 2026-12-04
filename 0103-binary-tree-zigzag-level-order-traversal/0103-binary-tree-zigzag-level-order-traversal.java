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
    public static List<List<Integer>> bfs(TreeNode root,List<List<Integer>> ans){
        Queue<TreeNode> q=new LinkedList<>();
        int lev=0;
        q.add(root);
        Set<TreeNode> set=new HashSet<>();
        set.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            List<Integer> res=new ArrayList<>();
            for(int k=0;k<size;k++){
                TreeNode cur=q.poll();
                if(cur==null){
                    continue;
                }
                res.add(cur.val);
                if(cur.left!=null){
                        q.add(cur.left);
                }
                if(cur.right!=null){
                    q.add(cur.right);
                }
            }
            lev++;
            ans.add(new ArrayList<>(res));

        }
        return ans;
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        int lev=0;
        
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        
        ans=bfs(root,ans);
        for(int i=0;i<ans.size();i++){
            if(i%2!=0){
                Collections.reverse(ans.get(i));
            }
        }
        return ans;

    }
}