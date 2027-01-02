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
    public List<List<Integer>> allRootToLeaf(TreeNode root) {
        //your code goes here
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;
        List<Integer> paths = new ArrayList<>();
        path(root, paths, ans);
        return ans;
    }
    void path(TreeNode root, List<Integer> paths, List<List<Integer>> ans){
        if(root == null) return;
        paths.add(root.data);

        if(root.left == null && root.right == null){
            ans.add(new ArrayList<>(paths));
        }else{
            path(root.left, paths, ans);
            path(root.right, paths, ans);
        }
        paths.remove(paths.size() - 1);
        
    }
}