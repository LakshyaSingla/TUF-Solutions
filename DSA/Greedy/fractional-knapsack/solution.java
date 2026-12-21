class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, long cap) {
        // Your code goes here
        int n = val.length;
        double[][] arr = new double[n][2];
        for(int i = 0; i < n; i++){
            arr[i][0] = (double) val[i] / wt[i];
            arr[i][1] = i;
        }
        Arrays.sort(arr, (a, b) -> Double.compare(b[0], a[0]));

        double total = 0.0;
        for(int i = 0; i < n; i++){
            int j = (int) arr[i][1];

            if(wt[j] <= cap){
                total += val[j];
                cap -= wt[j];
            }else{
                total += arr[i][0] * cap;
                break;
            }
        }
        return total;
    }
}