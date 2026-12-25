package Nested_If;

import java.util.Scanner;

public class ScholarshipEligibility08 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Percentage: ");
        int percent = sc.nextInt();

        System.out.println("Enter family income: ");
        int income = sc.nextInt();

        if(percent >= 80){
            if(income <= 300000){
                System.out.println("Scholarship eligible");
            } else{
                System.out.print("Not eligible: ");
            }
        } else{
            System.out.println("not eligible: ");
        }
    }

}
