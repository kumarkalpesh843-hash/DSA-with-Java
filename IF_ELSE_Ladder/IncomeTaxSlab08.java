package IF_ELSE_Ladder;

import java.util.Scanner;

public class IncomeTaxSlab08 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your income: ");
        int  income  = sc.nextInt();

        int tax;

        if(income <= 2500){
            tax = 0;
        } else if(income <= 5000){
            tax = (income * 5) / 100;
        } else if(income <= 10000){
            tax = income * 10 / 100;
        } else if(income <= 15000){
            tax = income * 15 / 100;
        } else{
            tax = income * 30 /100;
        }

        System.out.println("Income Tax = "+ tax);



    }

}
