class Solution {
    public int maxLen(int[] arr) {
        // Your code goes here
        int n = arr.length;
        int sum = 0, maxlen = 0;
        Map<Integer, Integer> mpp = new HashMap<>();
        for(int i = 0; i < n; i++){
            sum += arr[i];
            if(sum == 0) maxlen = i + 1;

            if(mpp.containsKey(sum)){
                maxlen = Math.max(maxlen, i - mpp.get(sum));
            }else{
                mpp.put(sum, i);
            }
        }
        return maxlen;
    }
}
