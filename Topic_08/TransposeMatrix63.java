public class TransposeMatrix63 {
    static int[][] transpose(int[][] matrix){
        int row = matrix.length, col = matrix[0].length;
        int arr[][] = new int[col][row];
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                arr[j][i] = matrix[i][j];
            }
        }
        return arr;

    }

    public static void main(String[] args){
            int[][] mat = {
            {1, 3, 3},
            {4, 5, 6},
            {7, 8, 9}
            
        };
        int[][] result = transpose(mat);

        System.out.println("Transpose Matrix: ");

        for(int i = 0; i < result.length; i++){
            for(int j = 0; j < result[i].length; j++){
                System.out.print(result[i][j]+ " ");
            }
            System.out.println();
        }
    }

}
