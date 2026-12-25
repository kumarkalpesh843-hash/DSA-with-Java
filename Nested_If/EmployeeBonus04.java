package Nested_If;

import java.util.Scanner;

public class EmployeeBonus04 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee service in year: ");
        int year = sc.nextInt();

        System.out.println("Enter a Salary: ");
        int salary = sc.nextInt();

        if(year > 5){
            if(salary < 30000){
                System.out.println("Bonus Eligible: ");
            } else{
                System.out.println("Not Eligible: ");
            }
        } else{
            System.out.println("Not Eligible: ");
        }
    }

}
