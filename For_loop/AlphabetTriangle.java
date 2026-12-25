package For_loop;

import java.util.Scanner;

public class AlphabetTriangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        for(int i = 65; i <= n+1; i++){
            for(int j = 65; i <= i; j++){
                System.out.print((char) j);
            }
            System.out.println();
        }


    }

}
