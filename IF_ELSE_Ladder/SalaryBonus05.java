package IF_ELSE_Ladder;

import java.util.Scanner;

public class SalaryBonus05 {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Salary");
        int salary = sc.nextInt();

        double bonus;

        if(salary > 3000){
            bonus = salary * 0.10;

        } else{
            bonus = salary * 0.05;
        }

        System.out.println("Salary = "+ salary);
        System.out.println("Bonus = "+ bonus);
        System.out.println("Total Salary = "+ (salary + bonus));


    }

}
