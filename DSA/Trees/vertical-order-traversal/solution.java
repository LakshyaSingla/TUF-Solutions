/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/
class Trio{
    TreeNode root;
    int x;
    int level;
    Trio(TreeNode root, int x, int level){
        this.root = root;
        this.x = x;
        this.level = level;
    }
}
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        //your code goes here
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;

        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> yMap = new TreeMap<>();
        Queue<Trio> q = new LinkedList<>();
        q.offer(new Trio(root, 0, 0));
        while(!q.isEmpty()){
            int s = q.size();
            for(int i = 0; i < s; i++){
                Trio trio = q.poll();
                TreeNode node = trio.root;
                int x = trio.x;
                int level = trio.level;

                if(!yMap.containsKey(x)){
                    yMap.put(x, new TreeMap<>());
                }
                if(!yMap.get(x).containsKey(level)){
                    yMap.get(x).put(level, new PriorityQueue<>());
                }
                yMap.get(x).get(level).offer(node.data);

                if(node.left != null) q.offer(new Trio(node.left, x - 1, level + 1));
                if(node.right != null) q.offer(new Trio(node.right, x + 1, level + 1));
            }
        }
        for(TreeMap<Integer, PriorityQueue<Integer>> mpp : yMap.values()){
            List<Integer> col = new ArrayList<>();
            for(PriorityQueue<Integer> pq : mpp.values()){
                while(!pq.isEmpty()){
                    col.add(pq.poll());
                }
            }
            ans.add(col);
        }
        return ans;
    }   
}