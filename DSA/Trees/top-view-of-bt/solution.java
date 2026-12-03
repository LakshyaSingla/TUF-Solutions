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
        if(root == null) return ans;

        Queue<Pair> q = new LinkedList<>();
        Map<Integer, Integer> mpp = new TreeMap<>();

        q.offer(new Pair(root, 0));
        while(!q.isEmpty()){
            Pair pair = q.poll();
            TreeNode node = pair.node;
            int x = pair.x;

            if(!mpp.containsKey(x)){
                mpp.put(x, node.data);
            }

            if(node.left != null) q.offer(new Pair(node.left, x - 1));
            if(node.right != null) q.offer(new Pair(node.right, x + 1));
        }
        for(int value : mpp.values()){
            ans.add(value);
        }
        return ans;
    }   
}