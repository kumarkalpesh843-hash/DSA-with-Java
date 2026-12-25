package IF_ELSE_Statement;

import java.util.Scanner;

public class LargestTwoNumber04 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st number: ");
        int num1 = sc.nextInt();

        System.out.println("Enter 2nd number: ");
        int num2 = sc.nextInt();

        if(num1 > num2){
            System.out.println("Largest number of firsr = "+ num1);
        } else{
            System.out.println("Largest number of second = "+ num2);
        }
    }

}
