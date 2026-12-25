package Nested_If;

import java.util.Scanner;

public class SmallestThreeNumber02 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three Number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c= sc.nextInt();

        if(a < b){
            if(a < c){
                System.out.println("Smallest = "+ a);
            } else{
                System.out.println("Smallest = "+ c);
            }
        } if(b < c){
            System.out.println("Smallest = "+ b);
        } else{
            System.out.println("Smallest = "+ c);
        }
    }

}
