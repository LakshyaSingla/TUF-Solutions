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
    int x;
    Pair(TreeNode node, int x){
        this.node = node;
        this.x = x;
    }
}
class Solution {
    public List<Integer> topView(TreeNode root) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> mpp = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        while(!q.isEmpty()){
            Pair pair = q.poll();
            TreeNode curr = pair.node;
            int x = pair.x;
            if(!mpp.containsKey(x)){
                mpp.put(x, curr.data);
            }
            if(curr.left != null) q.offer(new Pair(curr.left, x - 1));
            if(curr.right != null) q.offer(new Pair(curr.right, x + 1));
        }
        for(int val : mpp.values()){
            ans.add(val);
        }
        return ans;
    }   
}