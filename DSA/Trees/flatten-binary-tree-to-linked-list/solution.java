/* class TreeNode {
       int val;
       TreeNode left, right;
       TreeNode(int x) { val = x; }
   }
*/

class Solution {
    TreeNode prev = null;
    public void flatten(TreeNode root) {
        // Your code goes here
        if(root == null) return;

        flatten(root.right);
        flatten(root.left);

        root.right = prev;
        root.left = null;

        prev = root;
    }
}