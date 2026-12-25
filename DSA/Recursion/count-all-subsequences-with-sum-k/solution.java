class Solution {
    int countSum(int i, int[] nums, int k){
        if(k == 0) return 1;
        if(k < 0 || i == nums.length) return 0;
        int a = countSum(i + 1, nums, k - nums[i]);
        int b = countSum(i + 1, nums, k);
        return a + b;
    }
    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        //your code goes here
        return countSum(0, nums, k);
    }
}