package DSA_Practice;

import java.util.Scanner;

public class GreaterThan100 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = sc.nextInt();

        if(num >= 100){
            System.out.println("Greater the 100");
        } else{
            System.out.println("Not Greater than 100");
        }
        
    }

}
