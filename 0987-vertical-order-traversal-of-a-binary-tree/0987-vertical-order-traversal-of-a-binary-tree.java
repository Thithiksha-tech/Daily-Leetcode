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
    static List<List<Integer>> ans;
    public static List<List<Integer>> solve(TreeNode root){
        Queue<int[]> q=new LinkedList<>();
        Queue<TreeNode> qt=new LinkedList<>();
        List<int[]> map=new ArrayList<>();
        q.add(new int[]{0,0});
        qt.add(root);
        map.add(new int[]{0,0,root.val});
        while(!q.isEmpty()){
            int size=q.size();
            for(int k=0;k<size;k++){
                int[] cur=q.poll();
                int x=cur[0];
                int y=cur[1];
                TreeNode tree=qt.poll();
                if(tree.left!=null){
                    qt.add(tree.left);
                    q.add(new int[]{x+1,y-1});
                    map.add(new int[]{x+1,y-1,tree.left.val});

                }
                if(tree.right!=null){
                    qt.add(tree.right);
                    q.add(new int[]{x+1,y+1});
                    map.add(new int[]{x+1,y+1,tree.right.val});
                }
            }

        }
        int prevcol=Integer.MIN_VALUE;
        Collections.sort(map, (a, b) -> {
                            if (a[1] != b[1]) return Integer.compare(a[1], b[1]); // 1. Compare column (y)
                            if (a[0] != b[0]) return Integer.compare(a[0], b[0]); // 2. Compare row (x)
                            return Integer.compare(a[2], b[2]);                   // 3. Compare node value
        });
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<map.size();i++){
            int[] cur=map.get(i);
            int col=cur[1];
            int val=cur[2];
            if(col!=prevcol){
                ans.add(new ArrayList<>());
                prevcol=col;
            }
            ans.get(ans.size()-1).add(val);

        }
        return ans;

    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        ans=new ArrayList<>();
        ans=solve(root);
        return ans;

        
        
    }
}