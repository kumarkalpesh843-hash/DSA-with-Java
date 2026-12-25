package DSA_Practice;

import java.util.Scanner;

public class Divisible {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        // if(num%5 == 0){
        //     System.out.println("Divisible by 5");
        // }

        if(num%10 == 0){
            System.out.println("Divisible by 10");
        }

    }

}
