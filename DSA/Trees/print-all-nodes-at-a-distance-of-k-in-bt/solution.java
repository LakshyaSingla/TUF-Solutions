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
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        //your code goes here
        Map<TreeNode, TreeNode> mpp = new HashMap<>();
        markParents(root, mpp);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        int distance = 0;
        while(!q.isEmpty()){

            int size = q.size();
            if(distance == k) break;
            distance++;

            for(int i = 0; i < size; i++){
                TreeNode node = q.poll();
                if(node.left != null && !visited.contains(node.left)){
                    q.offer(node.left);
                    visited.add(node.left);
                }
                if(node.right != null && !visited.contains(node.right)){
                    q.offer(node.right);
                    visited.add(node.right);
                }
                TreeNode parent = mpp.get(node);
                if(parent != null && !visited.contains(parent)){
                    q.offer(parent);
                    visited.add(parent);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            ans.add(q.poll().data);
        }
        return ans;
    }
    void markParents(TreeNode root, Map<TreeNode, TreeNode> mpp){
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node.left != null){
                q.offer(node.left);
                mpp.put(node.left, node);
            }
            if(node.right != null){
                q.offer(node.right);
                mpp.put(node.right, node);
            }
        }
    }
}