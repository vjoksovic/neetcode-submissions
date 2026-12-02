class Solution {
       public boolean isValidSudoku(char[][] board) {

        for (int i = 0; i < 9; i++) {
            Set<Character> rowSet = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                if (rowSet.contains(board[i][j])) return false;
                rowSet.add(board[i][j]);
            }
        }

        for (int i = 0; i < 9; i++) {
            Set<Character> colSet = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[j][i] == '.') {
                    continue;
                }
                if (colSet.contains(board[j][i])) return false;
                colSet.add(board[j][i]);
            }
        }

        for (int s = 0; s < 9; s++) {
            Set<Character> boxSet = new HashSet<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int row = (s/3) * 3+i;
                    int col = (s%3) * 3+j;
                    if (board[row][col] == '.') {
                        continue;
                    }
                    if (i/3 <= s && j/3 <=s) {
                        if (boxSet.contains(board[row][col])) return false;
                        boxSet.add(board[row][col]);
                    }
                }
            }
        }

        return true;
    }
}
