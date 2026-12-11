/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 * }
 */

class Solution {
    public int[] findMinMax(TreeNode root) {
        // Your code goes here
        TreeNode max = root;
        TreeNode min = root;

        while(min.left != null){
            min = min.left;
        }
        while(max.right != null){
            max = max.right;
        }
        return new int[]{min.val, max.val};

    }
}