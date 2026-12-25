class Solution {
    public boolean checkSubsequenceSum(int[] nums, int k) {
         //your code goes here
         return checker(0, nums, k);
    }
    boolean checker(int i, int[] nums, int k){
        if(k == 0) return true;

        if(k < 0 || i == nums.length) return false;
        return checker(i + 1, nums, k - nums[i]) || checker(i + 1, nums, k);
    }
}