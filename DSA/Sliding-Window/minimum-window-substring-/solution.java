class Solution {
    public String minWindow(String s, String t) {
        //your code goes here
        int n = s.length();
        int m = t.length();

        int min = Integer.MAX_VALUE, sIndex = -1, l = 0, r= 0, count = 0;
        int[] hash = new int[256];
        for(int i = 0; i < m; i++){
            hash[t.charAt(i)]++;
        }
        while(r < n){
            if(hash[s.charAt(r)] > 0){
                count++;
            }
            hash[s.charAt(r)]--;
            while(count == m){
                int len = r - l + 1;
                if(len < min){
                    min = len;
                    sIndex = l;
                }
                hash[s.charAt(l)]++;
                if(hash[s.charAt(l)] > 0) count--;
                l++;
            }
            r++;
        }
        return (sIndex == -1) ? "" : s.substring(sIndex, sIndex + min);
    }
}