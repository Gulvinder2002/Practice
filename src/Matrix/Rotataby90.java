package Matrix;

import static Matrix.Transpose.transpose;
import static java.util.Collections.swap;

public class Rotataby90 {

    public void Rotate(int[][] matrix) {
        transpose(matrix);
        int top=0;
        int bottom=matrix.length-1;
        while(top<=bottom) {
            for(int i=0;i<matrix.length;i++) {
                int temp=matrix[top][i];
                matrix[top][i]=matrix[bottom][i];
                matrix[bottom][i]=temp;
            }
            top++;
            bottom--;
        }
    }
    public int[][] rotate90(int[][] mat) {
        int n = mat.length;
        int[][] res = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[n - 1 - i][j] = mat[j][i];
            }
        }

        return res;
    }
}
