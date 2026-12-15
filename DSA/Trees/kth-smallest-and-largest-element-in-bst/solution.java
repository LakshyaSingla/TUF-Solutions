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
    void min(TreeNode root, List<Integer> temp){
        
        if(root == null) return;
        min(root.left, temp);
        temp.add(root.data);
        min(root.right, temp);
    }
    void max(TreeNode root, List<Integer> temp){
        if(root == null ) return;
        max(root.right, temp);
        temp.add(root.data);
        max(root.left, temp);
    }
    public List<Integer> kLargesSmall(TreeNode root, int k) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();
        List<Integer> min = new ArrayList<>();
        List<Integer> max = new ArrayList<>();

        min(root, min);
        max(root, max);

        ans.add(min.get(k - 1));
        ans.add(max.get(k - 1));
        return ans;
    }
}