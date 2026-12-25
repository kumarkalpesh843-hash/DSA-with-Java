import java.util.Scanner;

public class Question04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int i = 1;

        while(i <= n){
            if(i != 0){
                System.out.println("Odd number: "+ i);
            }
            i++;
        }

    }

}
