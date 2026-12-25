import java.util.Scanner;
public class Question02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = n;

        while(i >= 1){
            System.out.print(i+ " ");
            i--;
        }
    }

}
