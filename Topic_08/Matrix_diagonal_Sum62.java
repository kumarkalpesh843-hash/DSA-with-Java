public class Matrix_diagonal_Sum62 {
    static int diagonalSum(int[][] mat){
        int n = mat.length;
        int sum = 0;

        for(int i = 0; i < n; i++){
            sum += mat[i][i];        // primary diagonal
            sum += mat[i][n-1-i];      // secondary diagonal
        }

        if(n % 2 == 1){
            sum -= mat[n/2][n/2];
        }
        return sum;
    }
    public static void main(String[] args){
        int[][] mat = {
            {1, 3, 3, 5},
            {4, 5, 6, 4},
            {7, 8, 9, 5}
            
        };

        System.out.println("Diagonal Sum = "+ diagonalSum(mat));
    }


}
