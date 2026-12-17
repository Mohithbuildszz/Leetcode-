/**
 * Definition for a binary tree node.
 * public lass TreeNode {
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
    int ans = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
       pathsum(root);
       return ans;
    } private int pathsum(TreeNode root){
         if(root == null){
            return 0;
        } 
        int leftnode = Math.max(0,pathsum(root.left));
        int rightnode = Math.max(0,pathsum(root.right));
        int result = leftnode + rightnode + root.val;
        ans =  Math.max(ans,result);
        return root.val + Math.max(leftnode,rightnode);
    }
}