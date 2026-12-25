package IF_ELSE_Ladder;

import java.util.Scanner;

public class AgeGroup09 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the age group: ");
        int age = sc.nextInt();

        if(age >= 1 && age <= 12){
            System.out.println("child");
        } else if(age >= 13 && age <= 19){
            System.out.println("Teenager");
        } else if(age >= 20 && age <= 59){
            System.out.println("Adult");
        } else {
            System.out.println("Senior Citizen: ");
        }
    }

}
