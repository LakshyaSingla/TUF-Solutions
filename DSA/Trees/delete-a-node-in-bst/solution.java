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
    TreeNode connector(TreeNode node){
        if(node.left == null){
            return node.right;
        }else if(node.right == null){
            return node.left;
        }

        TreeNode right = node.right;

        TreeNode left = node.left;
        while(left.right != null){
            left = left.right;
        }
        left.right = right;
        return node.left;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        //your code goes here
        if(root == null) return root;
        if(root.data == key){
           return connector(root);
        }
        TreeNode temp = root;
        while(temp != null){
            if(temp.data > key){
                if(temp.left != null && temp.left.data == key){
                    temp.left = connector(temp.left);
                    break;
                }else{
                    temp = temp.left;
                }
            }else{
                if(temp.right != null && temp.right.data == key){
                    temp.right = connector(temp.right);
                    break;
                }else{
                    temp = temp.right;
                }
            }
        }
        return root;
    }
}