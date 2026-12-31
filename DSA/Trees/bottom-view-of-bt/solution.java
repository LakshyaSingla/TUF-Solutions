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
    TreeNode n;
    int x;
    Pair(TreeNode n, int x){
        this.n = n;
        this.x = x;
    }
}
class Solution {
    public List<Integer> bottomView(TreeNode root) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        Map<Integer, Integer> mpp = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        while(!q.isEmpty()){
            Pair pair = q.poll();
            TreeNode node = pair.n;
            int x = pair.x;

            mpp.put(x, node.data);
            if(node.left != null) q.offer(new Pair(node.left, x - 1));
            if(node.right != null) q.offer(new Pair(node.right, x + 1));
        }
        for(int val : mpp.values()){
            ans.add(val);
        }
        return ans;
    }
}