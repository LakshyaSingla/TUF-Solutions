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
    public TreeNode searchBST(TreeNode root, int val) {
        //your code goes here
        while(root != null && root.data != val){
            root = (root.data > val) ? root.left : root.right;
        }
        return root;
    }
}