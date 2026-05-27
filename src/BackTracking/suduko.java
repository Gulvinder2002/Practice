package BackTracking;

public class suduko {
    // Check if it's safe to place num
    static boolean isSafe(int[][] mat, int row, int col, int num) {

        // Check row
        for (int x = 0; x < 9; x++)
            if (mat[row][x] == num)
                return false;

        // Check column
        for (int x = 0; x < 9; x++)
            if (mat[x][col] == num)
                return false;

        // Check 3x3 box
        int startRow = row - (row % 3);
        int startCol = col - (col % 3);

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (mat[startRow + i][startCol + j] == num)
                    return false;

        return true;
    }

    // Recursive function to print all solutions
    public static void solveSudokuRec(int[][] mat, int row, int col) {

        // Base case: if reached end → print solution
        if (row == 8 && col == 9) {
            printBoard(mat);
            return;
        }

        // Move to next row
        if (col == 9) {
            row++;
            col = 0;
        }

        // Skip already filled cells
        if (mat[row][col] != 0) {
            solveSudokuRec(mat, row, col + 1);
            return;
        }

        // Try numbers 1 to 9
        for (int num = 1; num <= 9; num++) {
            if (isSafe(mat, row, col, num)) {
                mat[row][col] = num;

                solveSudokuRec(mat, row, col + 1);

                // Backtrack
                mat[row][col] = 0;
            }
        }
    }

    // Function to print board
    static void printBoard(int[][] mat) {
        System.out.println("Solution:");
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Wrapper function
    public static void solveSudoku(int[][] mat) {
        solveSudokuRec(mat, 0, 0);
    }
    // ✅ main method for testing
}