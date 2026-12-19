class Solution {
    long MOD = (long) 1e9+7;
    long pow(long base, long exp){
        long ans = 1;
        while(exp > 0){
            if(exp % 2 == 1) ans = (ans * base) % MOD;

            base = (base * base) % MOD;
            exp /= 2;
        }
        return ans;
    }
    public int countGoodNumbers(long n) {
        // Your code goes here
        long even = (n + 1) / 2;
        long odd = n/ 2;
        long res = (pow(5, even) * pow(4, odd)) % MOD;
        return (int) res;
    }
}