/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/
class Pair{
    TreeNode node;
    int level;
    Pair(TreeNode node, int level){
        this.node = node;
        this.level = level;
    }
}
class Solution {
    public List<Integer> bottomView(TreeNode root) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        TreeMap<Integer, Integer> mpp = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        while(!q.isEmpty()){
            Pair pair = q.poll();
            TreeNode node = pair.node;
            int level = pair.level;

            mpp.put(level, node.data);
            if(node.left != null) q.offer(new Pair(node.left, level - 1));
            if(node.right != null) q.offer(new Pair(node.right, level + 1));
        }
        
        for(int value : mpp.values()){
            ans.add(value);
        }
        return ans;
    }
}