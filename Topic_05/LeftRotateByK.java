package Topic_05;

import java.util.Arrays;
import java.util.Scanner;

public class LeftRotateByK {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {10, 20, 30, 40, 50};
        int k = sc.nextInt();
        k = k%arr.length;
        int count = 0;
        for(int j = 0; j <= k; j++){
            int temp = arr[0];
            for(int i = 0; i < arr.length -1; i++){
                count++;
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = temp;
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(count);
    }

}
