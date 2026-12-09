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
    public void flatten(TreeNode root) {

        while (root != null) {

            if (root.left != null) {

                TreeNode temp = root.left;

                // Find the rightmost node of left subtree
                while (temp.right != null) {
                    temp = temp.right;
                }

                // Attach original right subtree
                temp.right = root.right;

                // Move left subtree to right
                root.right = root.left;

                // Make left null
                root.left = null;
            }

            root = root.right;
        }
    }
}
