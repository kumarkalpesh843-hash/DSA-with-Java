public class RotateImage65 {

    static void rotate(int[][] matrix){
        int n = matrix.length;

        // Step 1: transpose (in-place)
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: har row reverse
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n / 2; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n-1-j];
                matrix[i][n-1-j] = temp;
            }
        }
    }

    public static void main(String[] args){
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        rotate(mat);

    for(int i = 0; i < mat.length; i++){
        for(int j = 0; j < mat[i].length; j++){
            System.out.print(mat[i][j] + " ");
        }
            System.out.println();
        }
    }
}