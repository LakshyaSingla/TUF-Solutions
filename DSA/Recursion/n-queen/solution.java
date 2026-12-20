class Solution {

    boolean isValid(List<String> board, int row, int col){
        int r = row, c = col;
        while(r >= 0){
            if(board.get(r).charAt(c) == 'Q') return false;
            r--;
        }
        r = row;
        while(r >= 0 && c >= 0){
            if(board.get(r).charAt(c) == 'Q') return false;

            r--;
            c--;
        }
        r = row;
        c = col;
        while(r >= 0 && c <board.size()){
            if(board.get(r).charAt(c) == 'Q') return false;
            r--;
            c++;
        }
        return true;
    }
    void backtrack(List<String> board, List<List<String>> ans, int row){
        int n = board.size();

        if(row == n){
            ans.add(new ArrayList<>(board));
            return;
        }

        for(int col = 0; col < n; col++){
            if(isValid(board, row, col)){
                char[] arr = board.get(row).toCharArray();
                arr[col] = 'Q';
                board.set(row, new String(arr));
                backtrack(board, ans, row + 1);
                arr[col] = '.';
                board.set(row, new String(arr));
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        //your code goes here
        List<List<String>> ans = new ArrayList<>();
        List<String> board = new ArrayList<>();
        String st = "";
        for(int i = 0; i < n; i++){
            st = st + '.';
        }
        for(int i = 0; i < n; i++){
            board.add(st);
        }
        backtrack(board, ans, 0);
        return ans;
    }
}