package org.example;

public class SudokuValidator {
    public boolean isValidSolution(int[][] board) {
        for (int i = 0; i < 9; i++) {
            if (!isValidRow(board, i) || !isValidCol(board, i)) {
                return false;
            }
        }
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                if (!isValidSubgrid(board, row, col)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValidRow(int[][] board, int row) {
        boolean[] seen = new boolean[10];
        for (int num : board[row]) {
            if (num != 0) {
                if (seen[num]) return false;
                seen[num] = true;
            }
        }
        return true;
    }

    private boolean isValidCol(int[][] board, int col) {
        boolean[] seen = new boolean[10];
        for (int[] ints : board) {
            int num = ints[col];
            if (num != 0) {
                if (seen[num]) return false;
                seen[num] = true;
            }
        }
        return true;
    }

    private boolean isValidSubgrid(int[][] board, int startRow, int startCol) {
        boolean[] seen = new boolean[10];
        for (int row = startRow; row < startRow + 3; row++) {
            for (int col = startCol; col < startCol + 3; col++) {
                int num = board[row][col];
                if (num != 0) {
                    if (seen[num]) return false;
                    seen[num] = true;
                }
            }
        }
        return true;
    }
}
