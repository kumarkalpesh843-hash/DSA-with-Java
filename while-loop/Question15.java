import java.util.Scanner;

public class Question15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        long rev = 0;

        while(n != 0){
            int digit = n%10;
            rev = rev*10 + digit;
            n = n/10;

        }
        if(rev == original){
            System.out.print("Palindrom number: ");
        } else System.out.println("not palndrome");
    }
}
