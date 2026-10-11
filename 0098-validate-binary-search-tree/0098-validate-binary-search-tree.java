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
    public boolean isValidBST(TreeNode root) {
        return checkisValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private boolean checkisValid(TreeNode root, long min, long max) {
        //min, max -> gives the range for each node
        if(root == null) return true;
        if(root.val <= min || root.val >= max) return false;
        return checkisValid(root.left, min, root.val) &&
                checkisValid(root.right, root.val, max);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna