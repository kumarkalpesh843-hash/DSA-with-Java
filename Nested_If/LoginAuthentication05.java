package Nested_If;

import java.util.Scanner;

public class LoginAuthentication05 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username: ");
        String username = sc.next();

        System.out.println("Enter password: ");
        String password  = sc.next();

        if(username.equals("Admin")){
            if(password.equals("1234")){
                System.out.println("Login Successfully:");
            } else{
                System.out.println("Wrong Password");
            }
        } else{
            System.out.println("Invalid Username: ");
        }
    }

}
