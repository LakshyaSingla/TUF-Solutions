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
    public boolean isSymmetric(TreeNode root) {
        //your code goes here
        return (root == null) || func(root.left, root.right);
    }
    boolean func(TreeNode left, TreeNode right){
        if(left == null || right == null){
            return (left == right);
        }
        if(left.data != right.data) return false;

        return func(left.left, right.right) && func(left.right, right.left);
    }
}