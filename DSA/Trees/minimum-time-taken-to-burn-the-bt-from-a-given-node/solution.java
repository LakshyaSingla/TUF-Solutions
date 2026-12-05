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
    public int timeToBurnTree(TreeNode root, int start) {
        //your code goes here
        Map<TreeNode, TreeNode> ParentMap = new HashMap<>();
        TreeNode target = markParent(root, start, ParentMap);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        int time = 0;
        while(!q.isEmpty()){
            boolean burnt = false;
            int size = q.size();
            for(int i = 0; i < size; i++){
                TreeNode node = q.poll();
                if(node.left != null && !visited.contains(node.left)){
                    q.offer(node.left);
                    visited.add(node.left);
                    burnt = true;
                }
                if(node.right != null && !visited.contains(node.right)){
                    q.offer(node.right);
                    visited.add(node.right);
                    burnt = true;
                }
                TreeNode parent = ParentMap.get(node);
                if(parent != null && !visited.contains(parent)){
                    q.offer(parent);
                    visited.add(parent);
                    burnt = true;
                }
            }
            if(burnt) time++;
        }
        return time;
    }
    TreeNode markParent(TreeNode root, int start, Map<TreeNode, TreeNode> ParentMap){
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        TreeNode target = null;
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node.data == start) target = node;
            if(node.left != null){
                q.offer(node.left);
                ParentMap.put(node.left, node);
            } 
            if(node.right != null){
                q.offer(node.right);
                ParentMap.put(node.right, node);
            }
        }
        return target;
    }
}