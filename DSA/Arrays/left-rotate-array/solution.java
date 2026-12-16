class Solution {
    void reverse(int[] nums, int l, int h){
        while(l < h){
            int temp = nums[l];
             nums[l] = nums[h];
             nums[h] = temp;
             l++;
             h--;
        }
    }
    public void rotateArray(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, n - k - 1);
        reverse(nums, n - k, n - 1);
    }
}