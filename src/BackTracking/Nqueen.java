package BackTracking;

public class Nqueen {

    int count = 0;

    public boolean isSafe(int board[][], int x, int y, int n) {

        // Check column
        for (int i = 0; i < x; i++) {
            if (board[i][y] == 1) return false;
        }

        // Upper-left diagonal
        for (int i = x, j = y; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) return false;
        }

        // Upper-right diagonal
        for (int i = x, j = y; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 1) return false;
        }

        return true;
    }

    public void solveNQUtil(int board[][], int row) {

        if (row == board.length) {
            count++;
            System.out.println("Solution " + count + ":");
            printBoard(board);
            return;
        }

        for (int col = 0; col < board.length; col++) {

            if (isSafe(board, row, col, board.length)) {

                board[row][col] = 1;

                solveNQUtil(board, row + 1); // explore further

                board[row][col] = 0; // backtrack
            }
        }
    }

    public void printBoard(int board[][]) {
        for (int[] row : board) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void solve(int n) {
        int board[][] = new int[n][n];

        solveNQUtil(board, 0);

        System.out.println("Total solutions: " + count);
    }
}