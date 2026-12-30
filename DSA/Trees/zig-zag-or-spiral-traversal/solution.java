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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        //your code goes here
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;
        boolean LtoR = true;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int s = q.size();
            List<Integer> level = new ArrayList<>();
            for(int i = 0; i < s; i++){
                TreeNode node = q.poll();
                level.add(node.data);
                if(node.left != null) q.offer(node.left);
                if(node.right != null) q.offer(node.right);

            }
            if(!LtoR) Collections.reverse(level);

            LtoR = !LtoR;
            ans.add(level);
        }
        return ans;
    }
}