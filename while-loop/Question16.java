import java.util.Scanner;
public class Question16 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter the digit to count: ");
        int target = sc.nextInt();

        n = Math.abs(n);
        int count = 0;

        if(n == 0 && target == 0){
            count = 1;
        }
        while(n != 0){
            int digit = n%10;
            if(digit == target){
                count++;
            }
            n = n/10;
        }
        System.out.println("Count = "+ count);
    }

}
