package Nested_If;

import java.util.Scanner;
import java.util.concurrent.Flow.Subscriber;

public class TriangleValidity07 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a > 0 && b > 0 && c > 0){
            if(a + b > c){
                if(a + c > b){
                    if(b + c > a){
                        System.out.println("Valid Triangle");
                    } else {
                        System.out.println("Invalid Triangle");
                    } 
                } else {
                    System.out.println("Invalid Triangle");
                }
            } else{
                System.out.println("Side must be positive: ");
            }
        }
    }
}
