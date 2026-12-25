package IF_ELSE_Ladder;

import java.util.Scanner;

public class ElectricityBill07 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter electricity unit: ");
        int unit = sc.nextInt();

        int bill;

        if(unit <= 100){
            bill = unit * 5;
        } else if(unit <= 200){
            bill = unit * 7;
        } else {
            bill = unit * 10;
        }
        System.out.println("Electricity Bill = Rs. "+ bill);
    }
    

}
