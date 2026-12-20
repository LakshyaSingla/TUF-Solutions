class Solution {
    public void solveSudoku(char[][] board) {
        //your code goes here
        solver(board);
    }
    boolean isValid(char[][] board, int i, int j, char digit){
        
        for(int k = 0; k < 9; k++){
            if(board[i][k] == digit || board[k][j] == digit) return false;
        }

        int row = (i / 3) * 3;
        int col = (j / 3 ) * 3;
        for(int r = row; r <= row + 2; r++){
            for(int c = col; c <= col + 2; c++){
                if(board[r][c] == digit) return false;
            }
        }
        return true;
    }
    boolean solver(char[][] board){
        int n = 9;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == '.'){
                    for(char digit = '1'; digit <= '9'; digit++){
                        if(isValid(board, i, j, digit)){
                            board[i][j] = digit;
                            if(solver(board)) return true;
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}