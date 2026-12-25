package For_loop;

import java.util.Scanner;

public class ReverseRightTriangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row: ");
        int row = sc.nextInt();

        for(int i = 1; i <= row; i++){
            for(int j = row; j >= i; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
