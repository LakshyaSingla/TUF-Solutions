class Solution {
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) {
        //your code goes here
        int i = 0, n = Intervals.length;
        List<int[]> arr = new ArrayList<>();
        while(i < n && Intervals[i][1] < newInterval[0]){
            arr.add(Intervals[i]);
            i++;
        }
        while(i < n && Intervals[i][0] <= newInterval[1]){
            newInterval[0] = Math.min(newInterval[0], Intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], Intervals[i][1]);
            i++;
        }
        arr.add(newInterval);
        while(i < n){
            arr.add(Intervals[i]);
            i++;
        }
        int[][] ans = new int[arr.size()][2];
        for(int j = 0; j < arr.size(); j++){
            ans[j][0] = arr.get(j)[0];
            ans[j][1] = arr.get(j)[1];
        }
        return ans;
    }
}