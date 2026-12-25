package IF_ELSE_Ladder;

import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st numbers");
        int a = sc.nextInt();

        System.out.println("Enter 2nd number: ");
        int b = sc.nextInt();

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.println("Enter your choice: ");
        int choice = sc.nextInt();


        if(choice == 1){
            System.out.println("Addition = "+ (a+b));
        } else if(choice == 2){
            System.out.println("Subtraction = "+ (a - b));
        } else if(choice == 3){
            System.out.println("Multiplication = "+ (a * b));
        }else if(choice == 4){
            if(b != 0){
                System.out.println("Division = "+ (a/b));
            } else{
                System.out.println("Cannot divide by zero");
            }
        } else{
            System.out.println("invalid choice");
        }
    }

}
