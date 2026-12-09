class Solution {
    int[] NSE(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()) ans[i] = n;
            else ans[i] = st.peek();

            st.push(i);
        }
        return ans;
    }

    int[] PSE(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            if(st.isEmpty()) ans[i] = -1;
            else ans[i] = st.peek();

            st.push(i);
        }
        return ans;
    }
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] PSE = PSE(arr);
        int[] NSE = NSE(arr);

        int mod = (int) 1e9 + 7;
        long sum = 0;
        for(int i = 0; i < n; i++){
            int left = i - PSE[i];
            int right = NSE[i] - i;
            long freq = left * right * 1L;
            long val = (freq * arr[i]) % mod;
            sum = (sum + val) % mod;
        }
        return (int) sum;
    }
}
