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
      List<List<Integer>> li = new ArrayList<>();
    public List<List<Integer>> levelOrder(TreeNode root) {
      dfs(root,0);
      return li;
    }
    private void dfs(TreeNode node,int depth){
        if(node==null){
            return;
        }
        if(li.size()==depth){
            li.add(new ArrayList<>());
        }
        li.get(depth).add(node.val);
        dfs(node.left,depth+1);
        dfs(node.right,depth+1);
    }
}
