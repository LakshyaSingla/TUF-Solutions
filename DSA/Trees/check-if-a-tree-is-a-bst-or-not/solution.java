/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/

class Solution {
    public boolean isBST(TreeNode root) {
        //your code goes here
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    boolean isValid(TreeNode root, long min, long max){
        if(root == null) return true;

        if(root.data <= min || root.data >= max) return false;

        return isValid(root.left, min, root.data) && isValid(root.right, root.data, max);
    }
}