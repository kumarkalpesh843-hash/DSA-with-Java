package Nested_If;

import java.util.Scanner;

public class AdmissionEligibility06 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a 12th percentage:");
        int percentage = sc.nextInt();

        System.out.println("Enter Entrance marks: ");
        int marks = sc.nextInt();

        if(percentage >= 60){
            if(marks >= 50){
                System.out.println("Admission eligible: ");
            } else{
                System.out.println("Not Eligible: ");
            }
        } else{
            System.out.println("not eligible: ");
        }
    }

}
