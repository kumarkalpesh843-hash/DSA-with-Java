package For_loop;

import java.util.Scanner;

public class factorial02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        long fact = 1;

        for(int i = 1; i <= num; i++){
            fact = fact*i;
        }
        System.out.println("factorial = "+ fact);

    }

}
