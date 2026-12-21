class Solution {
    public int[] JobScheduling(int[][] Jobs) {
        //your code goes here
        int n = Jobs.length;
        int[] deadline = new int[n];
        int max = 0, count = 0;
        Arrays.sort(Jobs, (a, b) -> Integer.compare(b[2], a[2]));
        for(int i = 0; i < n; i++){
            for(int j = Jobs[i][1] - 1; j >= 0; j--){
                if(deadline[j] == 0){
                    deadline[j] = Jobs[i][0];
                    max += Jobs[i][2];
                    count++;
                    break;
                }
            }
        }
        return new int[]{count, max};
    }
}