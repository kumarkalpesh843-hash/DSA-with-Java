package IF_ELSE_Statement;

import java.util.Scanner;

public class FailOrPass03 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        if(num >= 21){
            System.out.println("Pass");
        } else{
            System.out.println("Fail");
        }
    }

}
