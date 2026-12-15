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
    public TreeNode lca(TreeNode root, int p, int q) {
        //your code goes here
        if(root == null) return null;

        int val = root.data;
        if(val > p && val > q){
            return lca(root.left, p, q);
        }
        if(val < p && val < q){
            return lca(root.right, p, q);
        }
        return root;
    }
}