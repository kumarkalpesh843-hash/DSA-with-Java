import java.util.Scanner;
public class Question20 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        // Count digits
        while(temp > 0){
            count++;
            temp = temp/10;
        }
        temp = num;

        // Calculate Armstrong sum
        while(temp > 0){
            int digit = temp%10;
            int power = 1;
            int i = 1;

            while(i <= count){
                power = power*digit;
                i++;
            }
            sum = sum + power;

            temp = temp/10;
        }
        if(sum == original){
            System.out.println(original + " is an Armstrong Number");
        }else{
            System.out.println(original + " is not an Armstrong Number");
        }

    }

}
