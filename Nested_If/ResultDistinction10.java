package Nested_If;

import java.util.Scanner;

public class ResultDistinction10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your marks ");
        int marks = sc.nextInt();

        if(marks >= 33){
            if(marks >= 75){
                System.out.println("Distinction");
            } else{
                System.out.println("Pass");
            }
        } else{
            System.out.println("fail");
        }
    }

}
