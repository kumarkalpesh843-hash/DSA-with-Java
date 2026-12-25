package Topic_05;

import java.util.Scanner;
public class SumOfElemnts {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int sum = 0;

        for(int i = 0; i < arr.length; i++){
            System.out.println( "th element");
            arr[i] = sc.nextInt();
            sum = sum +arr[i];
        }
        System.out.println("Sum  = "+ sum);
        
    }

}
