package Nested_If;

import java.util.Scanner;

public class VotingCheak03 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        if(age >= 18){
            if(age <= 60){
                System.out.println("Eligible for vote: ");

            }else{
                System.out.println("Senior Citizen");
                System.out.println("Eligible for vote");
            }
        } else {
            System.out.println("Not Eligible for vote: ");
        }
    }

}
