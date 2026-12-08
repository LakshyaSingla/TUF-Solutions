class Solution {
    public int longestSubarray(int[] nums, int k) {
       int sum = 0, maxlen = 0;

       Map<Integer, Integer> mpp = new HashMap<>();
       for(int i = 0; i < nums.length; i++){
        sum += nums[i];
        if(sum == k) maxlen = i + 1;

        int rem = sum - k;
        if(mpp.containsKey(rem)){
            int len = i - mpp.get(rem);
            maxlen = Math.max(len, maxlen);
        }

        if(!mpp.containsKey(sum)){
            mpp.put(sum, i);
        }
       }
       return maxlen;
    }
}