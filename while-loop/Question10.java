import java.util.Scanner;
public class Question10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (x): ");
        int x = sc.nextInt();
        System.out.print("Enter power (y): ");
        int y = sc.nextInt();

        long result = 1; 
        int i = 1;

        while(i <= y){
            result = result * x;
            i++;
        }
        System.out.println(result);
    }

}
