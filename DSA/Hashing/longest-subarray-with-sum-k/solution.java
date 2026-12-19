class Solution {
    public int longestSubarray(int[] nums, int k) {
       int n = nums.length;
       Map<Integer, Integer> mpp = new HashMap<>();

       int sum = 0, max = 0;
       for(int i = 0; i < n; i++){
        sum += nums[i];
        if(sum == k) max = Math.max(max, i + 1);

        int comp = sum - k;
        if(mpp.containsKey(comp)){
            int len = i - mpp.get(comp);
            max = Math.max(len, max);
        }

        if(!mpp.containsKey(sum)){
            mpp.put(sum, i);
        }
        
       }
       return max;
    }
}