import java.util.Scanner;
public class Question21 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = 1;
        int count = 0;

        if(n == 0){
            count  = 1;
        }
        while(n != 0){
            n = n/10;
            count++;

        }
        System.out.println(count);

    }

}
