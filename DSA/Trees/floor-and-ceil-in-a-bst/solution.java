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
    public List<Integer> floorCeilOfBST(TreeNode root, int key) {
        //your code goes here
        int floor = -1;
        int ceil = -1;

        TreeNode curr = root;
        while(curr != null){
            if(curr.data == key){
                floor = curr.data;
                break;
            }
            if(curr.data < key){
                floor = curr.data;
                curr = curr.right;
            }else{
                curr = curr.left;
            }
        }

        curr = root;
        while(curr != null){
            if(curr.data == key){
                ceil = curr.data;
                break;
            }
            if(curr.data > key){
                ceil = curr.data;
                curr = curr.left;
            }else{
                curr = curr.right;
            }
        }
        return Arrays.asList(floor, ceil);
    }
}