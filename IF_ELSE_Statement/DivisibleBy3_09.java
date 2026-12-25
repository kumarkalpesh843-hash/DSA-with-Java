package IF_ELSE_Statement;

import java.util.Scanner;

public class DivisibleBy3_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        if(num%3 == 0){
            System.out.println("Divisible by 3");
        } else{
            System.out.println("Not Divisible by 3");
        }
    }
}
