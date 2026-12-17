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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //your code goes here
        Map<Integer, Integer> mpp = new HashMap<>();

        for(int i = 0; i < inorder.length; i++){
            mpp.put(inorder[i], i);
        }
        return func(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, mpp);
    }
    TreeNode func(int[] preorder, int prestart, int preend, int[] inorder, int instart, int inend, Map<Integer, Integer> mpp){
        if(prestart > preend || instart > inend) return null;

        TreeNode root = new TreeNode(preorder[prestart]);

        int inRoot = mpp.get(root.data);
        int numleft = inRoot - instart;

        root.left = func(preorder, prestart + 1, prestart + numleft, inorder, instart, inRoot - 1, mpp);
        root.right = func(preorder, prestart + numleft + 1, preend, inorder, inRoot + 1, inend, mpp);
        return root;
    }
}