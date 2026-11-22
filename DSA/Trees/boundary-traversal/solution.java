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
    boolean isLeaf(TreeNode root){
        return root.left == null && root.right == null;
    }
    void addLeft(TreeNode root, List<Integer> ans){
        TreeNode curr = root.left;
        while(curr != null){
            if(!isLeaf(curr)){
                ans.add(curr.data);
            }
            if(curr.left != null){
                curr = curr.left;
            }else{
                curr = curr.right;
            }
        }
    }
    void addLeaf(TreeNode root, List<Integer> ans){
        if(isLeaf(root)){
            ans.add(root.data);
        }
        
        if(root.left != null) addLeaf(root.left, ans);
        if(root.right != null) addLeaf(root.right, ans);
    }
    void addRight(TreeNode root, List<Integer> ans){
        TreeNode curr = root.right;
        List<Integer> temp = new ArrayList<>();
        while(curr != null){
            if(!isLeaf(curr)){
                temp.add(curr.data);
            }
            if(curr.right != null){
                curr = curr.right;
            }else{
                curr = curr.left;
            }
        }
        for(int i = temp.size() - 1; i >= 0; i--){
            ans.add(temp.get(i));
        }
    }
    public List<Integer> boundary(TreeNode root) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        if(!isLeaf(root)) ans.add(root.data);

        addLeft(root, ans);
        addLeaf(root, ans);
        addRight(root, ans);
        return ans;
    }
}