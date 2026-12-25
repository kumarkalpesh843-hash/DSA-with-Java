import java.util.*;
public class Question_02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b = sc.nextInt();

        int sum = 0;

        sum = a + b;

        System.out.println("Sum of "+ a + " & "+ " is "+ sum);
    }

}
