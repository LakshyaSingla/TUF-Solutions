class Solution {
    void func(int start, int k, int n, List<Integer> curr, List<List<Integer>> ans){
        if(n == 0 && curr.size() ==k){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(n < 0 || curr.size() > k) return;

        for(int i = start; i <= 9; i++){
            if(i > n) break;

            curr.add(i);
            func(i + 1, k, n - i, curr ,ans);
            curr.remove(curr.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        //your code goes here
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        func(1, k, n, curr, ans);
        return ans;
    }
}