package Nested_If;

import java.util.Scanner;

public class LargestThreeNumber01 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st number: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        int b = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        int c = sc.nextInt();

        if(a > b){
            if(a > b){
                System.out.println("Largest = "+ a);
            }
            else{
                System.out.println("largest = "+ c);
            }
        }
        else{
            if(b > c){
                System.out.println("Largest = "+ b);
            } else {
                System.out.println("Largest  = "+ c);
            }
        }
    
        
    }

}
