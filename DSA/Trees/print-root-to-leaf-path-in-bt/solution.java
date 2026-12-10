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
        List<Integer> path = new ArrayList<>();
        findPath(root, path, ans);
        return ans;
    }
    void findPath(TreeNode root, List<Integer> path, List<List<Integer>> ans){
        if(root == null) return;
        path.add(root.data);

        if(root.left == null && root.right == null){
            ans.add(new ArrayList<>(path));
        }else{
            findPath(root.left, path, ans);
            findPath(root.right, path, ans);
        }
        path.remove(path.size() - 1);
        return;
    }
}