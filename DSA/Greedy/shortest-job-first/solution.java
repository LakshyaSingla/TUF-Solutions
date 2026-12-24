class Solution {
    public long solve(int[] bt) {
        //your code goes here
        Arrays.sort(bt);
        int n = bt.length;
        long wait = 0, time = 0;
        for(int num : bt){
            wait += time;
            time += num;
        }
        return wait / n;
    }
}