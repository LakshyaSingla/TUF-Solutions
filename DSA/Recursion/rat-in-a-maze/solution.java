class Solution {
    public List<String> findPath(int[][] grid) {
        //your code goes here
        int n = grid.length;
        if(grid[0][0] == 0 || grid[n - 1][n - 1] == 0) return new ArrayList<>();
        List<String> ans = new ArrayList<>();
        backtrack(0, 0, grid, ans, "");
        return ans;
    }
    void backtrack(int i, int j, int[][] grid, List<String> ans, String s){
        int n = grid.length;
        if(i == n - 1 && j == n - 1){
            ans.add(s);
            return;
        }
        if(i < 0 || j < 0 || i >= n || j >= n || grid[i][j] == 0) return;

        grid[i][j] = 0;
        backtrack(i + 1, j, grid, ans, s + 'D');
        backtrack(i - 1, j, grid, ans, s + 'U');
        backtrack(i, j + 1, grid, ans, s + 'R');
        backtrack(i, j - 1, grid, ans, s + 'L');
        grid[i][j] = 1;
    }
}