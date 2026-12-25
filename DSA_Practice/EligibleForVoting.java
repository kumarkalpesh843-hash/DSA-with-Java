package DSA_Practice;

import java.util.Scanner;

public class EligibleForVoting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a age: ");
        int age = sc.nextInt();

        if(age >= 18){
            System.out.println("Eligible for vote: ");
        } else{
            System.out.println("Not eligible for vote: ");
        }
        
    }

}
