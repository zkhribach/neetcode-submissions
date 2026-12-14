class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0 ; i<9;i++){
            if (!isValidRow(board, i) || !isValidCol(board, i)) return false;
        }
        for (int i = 0 ; i<3;i++){
            for (int j = 0 ; j<3;j++){
                if (!isValidBox(board, i, j)) return false;
            }
        }
        return true;
    }
    public boolean isValidRow(char[][] board, int row) {
        HashSet<Character> encounters = new HashSet<>();
        for (int i = 0 ; i<9;i++){
            if (board[row][i] != '.'){
                if (!encounters.add(board[row][i])){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isValidCol(char[][] board, int col) {
        HashSet<Character> encounters = new HashSet<>();
        for (int i = 0 ; i<9;i++){
            if (board[i][col] != '.'){
                if (!encounters.add(board[i][col])){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isValidBox(char[][] board,int boxrow,int boxcol){
        HashSet<Character> encounters = new HashSet<>();
        int[][] boxindex = new int[][] {{0,1,2},{3,4,5},{6,7,8}};

        for (int row : boxindex[boxrow]){
            for (int col : boxindex[boxcol]){
                if (board[row][col] != '.'){
                    if (!encounters.add(board[row][col])){
                        return false;
                    }
                }
            }
        }
        return true;
    }


}
