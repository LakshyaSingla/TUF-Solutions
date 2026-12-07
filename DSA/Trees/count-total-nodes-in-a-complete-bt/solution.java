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
    public int countNodes(TreeNode root) {
        //your code goes here
        if(root == null) return 0;

        int l = findleftheight(root);
        int r = findrightheight(root);

        if(l == r) return (1 << l) - 1;

        return 1 + countNodes(root.left) + countNodes(root.right);
    }
    int findleftheight(TreeNode root){
        if(root == null) return 0;
        int height = 0;
        while(root != null){
            height++;
            root = root.left;
        }
        return height;
    }
    int findrightheight(TreeNode root){
        int height = 0;
        while(root != null){
            height++;
            root = root.right;
        }
        return height;
    }
}