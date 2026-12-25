package Nested_If;

import java.util.Scanner;

public class BankLoan09 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Enter your salary ");
        int salary = sc.nextInt();

        System.out.println("Enter credit cart score: ");
        int credit = sc.nextInt();

        if(age >= 21){
            if(salary >= 25000){
                if(credit >=700){
                    System.out.println("Loan eligible ");
                } else{
                    System.out.println("not eligible: ");
                }
            } else{
                System.out.println("not eligible: ");
            }
        } else{
            System.out.println("not eligible: ");
        }
    }

}
