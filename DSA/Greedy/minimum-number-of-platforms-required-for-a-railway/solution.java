class Solution {
    public int findPlatform(int[] arrival, int[] departure) {
        //your code goes here
        Arrays.sort(arrival);
        Arrays.sort(departure);
        int n = arrival.length;
        int ans = 0;
        int count = 0;
        int l = 0, r= 0;
        while(l < n){
            if(arrival[l] <= departure[r]){
                count++;
                ans = Math.max(ans, count);
                l++;
            }else{
                count--;
                r++;
            }
            
        }
        return ans;
        
    }
}