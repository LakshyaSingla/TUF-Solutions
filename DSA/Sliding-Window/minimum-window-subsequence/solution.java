class Solution {
    public String minWindow(String s1, String s2) {
        // User code goes here
        int n1 = s1.length(), n2 = s2.length();
        int l = 0, r = 0, min = Integer.MAX_VALUE, sIndex = -1;
        while(l < n1){
            if(s1.charAt(l) == s2.charAt(r)){
                r++;
            }
            if(r == n2){
                int end = l;
                r--;
                while(r >= 0){
                    if(s1.charAt(l) == s2.charAt(r)){
                        r--;
                    }
                    l--;
                }
                l++;
                r = 0;
                int len = end - l + 1;
                if(len < min){
                    min = len;
                    sIndex = l;
                }
            }
            l++;

        }
        return (sIndex == -1) ? "" : s1.substring(sIndex, sIndex + min);
    }
}