class Solution {
    public int characterReplacement(String s, int k) {
        //your code goes here
        int l = 0, r= 0, max = 0, maxfreq = 0;
        int n = s.length();
        int[] hash = new int[256];
        while(r < n){
            hash[s.charAt(r)]++;
            maxfreq = Math.max(maxfreq, hash[s.charAt(r)]);

            int len = r - l + 1;
            if(len - maxfreq > k){
                hash[s.charAt(l)]--;
                l++;
            }
            if(len - maxfreq <= k){
                max = Math.max(max, len);
            }
            r++;
        }
        return max;
    }
}