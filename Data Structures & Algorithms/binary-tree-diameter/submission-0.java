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
    private class Int {
        int val;
        Int(int val) {
            this.val = val;
        }
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        Int ans = new Int(0);
        depthOfTree(root, ans);
        return ans.val;
    }
    
    public int depthOfTree(TreeNode root, Int ans) {
        if (root == null) return 0;
        int left = depthOfTree(root.left, ans);
        int right = depthOfTree(root.right, ans);
        ans.val = Math.max(ans.val, left + right);
        return 1 + Math.max(left, right);
    }
}