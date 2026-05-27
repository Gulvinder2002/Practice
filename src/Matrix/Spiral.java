package Matrix;

public class Spiral {
    public void spiral(int [][]mat){
        int left=0;
        int right=mat[0].length-1;
        int top=0;
        int bottom=mat.length-1;
        while(left<=right && top<=bottom){
            for(int i=left;i<=right;i++){
                System.out.println(mat[top][i]);
            }
            top++;
//            if(left<=right){
                for(int i=top;i<=bottom;i++){
                    System.out.println(mat[i][right]);
//                }
            }

            right--;
            if(top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.println(mat[bottom][i]);
                }
            }
            bottom--;
            if(left <= right) {
                for(int i=bottom;i>=top;i--){
                    System.out.println(mat[i][left]);
                }
            }

            left++;

        }


    }
}
