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
    public List<Integer> rightSideView(TreeNode root) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        func(root, 0, ans);
        return ans;
    }
    void func(TreeNode root, int level, List<Integer> ans){
        if(root == null) return;

        if(ans.size() == level){
            ans.add(root.data);
        }
        func(root.right, level + 1, ans);
        func(root.left, level + 1, ans);
    }
}