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
        int floor = -1, ceil = -1;
        TreeNode temp = root;
        while(temp != null){
            if(temp.data <= key){
                floor = temp.data;
                temp = temp.right;
            }else{
                temp = temp.left;
            }
        }
        temp = root;
        while(temp != null){
            if(temp.data >= key){
                ceil = temp.data;
                temp = temp.left;
            }else{
                temp = temp.right;
            }
        }
        return Arrays.asList(floor, ceil);
    }
}