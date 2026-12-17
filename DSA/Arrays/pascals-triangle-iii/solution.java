class Solution {
        List<Integer> genRow(int n){
            List<Integer> row = new ArrayList<>();
            row.add(1);
            long res = 1;
            for(int i = 1; i < n; i++){
                res *= n - i;
                res /= i;
                row.add((int) res);
            }
            return row;
        }
    public List<List<Integer>> pascalTriangleIII(int n) {
        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            ans.add(genRow(i));
        }
        return ans;
    }
}